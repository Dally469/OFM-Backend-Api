package com.dally.ofm_burundi_rwanda.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
public class FileUploadService {

    public static final String URL_PREFIX = "/api/files/";
    private static final Pattern SAFE_FOLDER = Pattern.compile("^[a-zA-Z0-9_-]{1,50}$");
    private static final Set<String> ALLOWED_IMAGE_TYPES =
            Set.of("image/jpeg", "image/jpg", "image/png", "image/gif", "image/webp");
    private static final Set<String> ALLOWED_EXTENSIONS =
            Set.of(".jpg", ".jpeg", ".png", ".gif", ".webp");

    private final NextcloudStorageService storage;

    @Value("${app.upload.max-file-size-bytes:512000}")
    private long maxFileSizeBytes;

    public FileUploadService(NextcloudStorageService storage) {
        this.storage = storage;
    }

    public String uploadFile(MultipartFile file, String subDirectory) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("No file provided");
        }
        String folder = normalizeSubDirectory(subDirectory);
        String filename = UUID.randomUUID() + extractExtension(file.getOriginalFilename());

        try {
            storage.upload(folder, filename, file.getBytes(), file.getContentType());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read uploaded file", e);
        }
        return URL_PREFIX + folder + "/" + filename;
    }

    public void deleteFile(String fileUrl) {
        if (fileUrl == null || !fileUrl.startsWith(URL_PREFIX)) {
            return;
        }
        String[] parts = fileUrl.substring(URL_PREFIX.length()).split("/");
        if (parts.length != 2 || !SAFE_FOLDER.matcher(parts[0]).matches()) {
            throw new IllegalArgumentException("Invalid file URL");
        }
        storage.delete(parts[0], validateFilename(parts[1]));
    }

    public boolean isValidImageFile(MultipartFile file) {
        if (file == null || file.isEmpty()) return false;
        String type = file.getContentType();
        if (type == null || !ALLOWED_IMAGE_TYPES.contains(type.toLowerCase(Locale.ROOT))) return false;
        try {
            return ALLOWED_EXTENSIONS.contains(extractExtension(file.getOriginalFilename()));
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    public boolean isValidFileSize(MultipartFile file) {
        return file != null && file.getSize() > 0 && file.getSize() <= maxFileSizeBytes;
    }

    public String normalizeSubDirectory(String subDirectory) {
        if (subDirectory == null || !SAFE_FOLDER.matcher(subDirectory.trim()).matches()) {
            throw new IllegalArgumentException("Invalid upload directory");
        }
        return subDirectory.trim();
    }

    public String validateFilename(String name) {
        if (name == null || !name.matches("^[a-fA-F0-9-]{36}\\.[a-z]{3,4}$")) {
            throw new IllegalArgumentException("Invalid file name");
        }
        return name;
    }

    private String extractExtension(String originalFilename) {
        if (originalFilename == null || originalFilename.isBlank()) {
            throw new IllegalArgumentException("Original filename is missing");
        }
        String clean = Paths.get(originalFilename).getFileName().toString();
        int dot = clean.lastIndexOf('.');
        if (dot < 0 || dot == clean.length() - 1) {
            throw new IllegalArgumentException("File extension is required");
        }
        return clean.substring(dot).toLowerCase(Locale.ROOT);
    }

    public boolean hasValidImageSignature(MultipartFile file) {
        try (InputStream in = file.getInputStream()) {
            byte[] h = in.readNBytes(12);
            if (h.length < 12) return false;

            boolean jpeg = (h[0] & 0xFF) == 0xFF && (h[1] & 0xFF) == 0xD8 && (h[2] & 0xFF) == 0xFF;
            boolean png  = (h[0] & 0xFF) == 0x89 && h[1] == 'P' && h[2] == 'N' && h[3] == 'G';
            boolean gif  = h[0] == 'G' && h[1] == 'I' && h[2] == 'F' && h[3] == '8';
            boolean webp = h[0] == 'R' && h[1] == 'I' && h[2] == 'F' && h[3] == 'F'
                    && h[8] == 'W' && h[9] == 'E' && h[10] == 'B' && h[11] == 'P';
            return jpeg || png || gif || webp;
        } catch (IOException e) {
            return false;
        }
    }
}