package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.custom.ApiResponse;
import com.dally.ofm_burundi_rwanda.entity.Gallery;
import com.dally.ofm_burundi_rwanda.service.GalleryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/galleries")
public class GalleryController {

    private final GalleryService galleryService;

    @Autowired
    public GalleryController(GalleryService galleryService) {
        this.galleryService = galleryService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllGalleries() {
        List<Gallery> galleries = galleryService.getAllGalleries();
        return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), true, "Galleries retrieved successfully", galleries)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getGalleryById(@PathVariable Long id) {
        return galleryService.getGalleryById(id)
                .map(gallery -> ResponseEntity.ok(
                        new ApiResponse(HttpStatus.OK.value(), true, "Gallery retrieved successfully", gallery)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Gallery not found with id: " + id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createGallery(@RequestBody Gallery gallery) {
        Gallery savedGallery = galleryService.createGallery(gallery);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(HttpStatus.CREATED.value(), true, "Gallery created successfully", savedGallery));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateGallery(@PathVariable Long id, @RequestBody Gallery galleryDetails) {
        Gallery updatedGallery = galleryService.updateGallery(id, galleryDetails);
        if (updatedGallery != null) {
            return ResponseEntity.ok(
                    new ApiResponse(HttpStatus.OK.value(), true, "Gallery updated successfully", updatedGallery));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Gallery not found with id: " + id));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteGallery(@PathVariable Long id) {
        boolean isDeleted = galleryService.deleteGallery(id);
        if (isDeleted) {
            return ResponseEntity.ok(
                    new ApiResponse(HttpStatus.OK.value(), true, "Gallery deleted successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Gallery not found with id: " + id));
        }
    }
}