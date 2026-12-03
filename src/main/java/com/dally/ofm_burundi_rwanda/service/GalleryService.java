package com.dally.ofm_burundi_rwanda.service;

import com.dally.ofm_burundi_rwanda.entity.Gallery;
import com.dally.ofm_burundi_rwanda.repository.GalleryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class GalleryService {

    private final GalleryRepository galleryRepository;

    @Autowired
    public GalleryService(GalleryRepository galleryRepository) {
        this.galleryRepository = galleryRepository;
    }

    public List<Gallery> getAllGalleries() {
        return galleryRepository.findAll();
    }

    public Optional<Gallery> getGalleryById(Long id) {
        return galleryRepository.findById(id);
    }

    public Gallery createGallery(Gallery gallery) {
        // Set creation timestamp
        gallery.setCreatedAt(LocalDateTime.now());
        return galleryRepository.save(gallery);
    }

    public Gallery updateGallery(Long id, Gallery galleryDetails) {
        return galleryRepository.findById(id)
                .map(existingGallery -> {
                    existingGallery.setTitle(galleryDetails.getTitle());
                    existingGallery.setDescription(galleryDetails.getDescription());
                    existingGallery.setImages(galleryDetails.getImages());
                    existingGallery.setUpdatedAt(LocalDateTime.now());
                    return galleryRepository.save(existingGallery);
                })
                .orElse(null);
    }

    public boolean deleteGallery(Long id) {
        return galleryRepository.findById(id)
                .map(gallery -> {
                    galleryRepository.delete(gallery);
                    return true;
                })
                .orElse(false);
    }
}