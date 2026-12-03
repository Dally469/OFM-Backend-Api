package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.custom.ApiResponse;
import com.dally.ofm_burundi_rwanda.service.FileUploadService;
import com.dally.ofm_burundi_rwanda.service.NextcloudStorageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private static final Logger log = LoggerFactory.getLogger(FileController.class);
    private static final int MAX_FILES_PER_REQUEST = 10;

    private static final Map<String, MediaType> MEDIA_TYPES = Map.of(
            "jpg", MediaType.IMAGE_JPEG,
            "jpeg", MediaType.IMAGE_JPEG,
            "png", MediaType.IMAGE_PNG,
            "gif", MediaType.IMAGE_GIF,
            "webp", MediaType.parseMediaType("image/webp")
    );

    private final FileUploadService uploadService;
    private final NextcloudStorageService storage;

    public FileController(FileUploadService uploadService, NextcloudStorageService storage) {
        this.uploadService = uploadService;
        this.storage = storage;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse> upload(@RequestParam("files") List<MultipartFile> files,
                                              @RequestParam("folder") String folder) {
        String safeFolder = uploadService.normalizeSubDirectory(folder); // 400 via handler if invalid

        if (files.isEmpty()) {
            return bad("No files provided");
        }
        if (files.size() > MAX_FILES_PER_REQUEST) {
            return bad("Too many files. Maximum is " + MAX_FILES_PER_REQUEST + " per upload");
        }

        // Validate everything first, so nothing is stored if one file is bad
        for (MultipartFile f : files) {
            String name = f.getOriginalFilename();
            if (!uploadService.isValidImageFile(f) || !uploadService.hasValidImageSignature(f)) {
                return bad("Invalid image: " + name + " (jpg, png, gif, webp only)");
            }
            if (!uploadService.isValidFileSize(f)) {
                return bad("File too large: " + name);
            }
        }

        List<String> urls = new ArrayList<>();
        try {
            for (MultipartFile f : files) {
                urls.add(uploadService.uploadFile(f, safeFolder));
            }
        } catch (RuntimeException e) {
            // Roll back files already stored in this request
            urls.forEach(this::deleteQuietly);
            throw e;
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(HttpStatus.CREATED.value(), true, "Files uploaded successfully", urls));
    }

    @GetMapping("/{folder}/{filename:.+}")
    public ResponseEntity<InputStreamResource> serve(@PathVariable String folder,
                                                     @PathVariable String filename) {
        String safeFolder = uploadService.normalizeSubDirectory(folder);
        String safeName = uploadService.validateFilename(filename);

        String ext = safeName.substring(safeName.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
        MediaType mediaType = MEDIA_TYPES.getOrDefault(ext, MediaType.APPLICATION_OCTET_STREAM);

        return storage.download(safeFolder, safeName)
                .map(resp -> {
                    HttpHeaders headers = new HttpHeaders();
                    headers.setContentType(mediaType); // from our extension, not from Nextcloud
                    resp.headers().firstValueAsLong("Content-Length").ifPresent(headers::setContentLength);
                    // UUID filenames never change, so the file is safe to cache for a long time
                    headers.setCacheControl(CacheControl.maxAge(365, TimeUnit.DAYS).cachePublic().immutable());
                    headers.set("X-Content-Type-Options", "nosniff");
                    headers.set(HttpHeaders.CONTENT_DISPOSITION, "inline");
                    return ResponseEntity.ok().headers(headers).body(new InputStreamResource(resp.body()));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse> delete(@RequestParam("url") String url) {
        uploadService.deleteFile(toPath(url));
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), true, "File deleted successfully"));
    }

    // ---------- helpers ----------

    /** Accepts "/api/files/x/y.jpg" or "http://host/api/files/x/y.jpg". */
    private String toPath(String url) {
        try {
            String path = URI.create(url.trim()).getPath();
            return path != null ? path : url;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid file URL");
        }
    }

    private void deleteQuietly(String url) {
        try {
            uploadService.deleteFile(url);
        } catch (RuntimeException e) {
            log.warn("Rollback could not delete {}", url, e);
        }
    }

    private ResponseEntity<ApiResponse> bad(String message) {
        return ResponseEntity.badRequest()
                .body(new ApiResponse(HttpStatus.BAD_REQUEST.value(), false, message));
    }
}