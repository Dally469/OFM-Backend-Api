package com.dally.ofm_burundi_rwanda.repository;

import com.dally.ofm_burundi_rwanda.entity.NewsletterSubscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NewsletterSubscriberRepository extends JpaRepository<NewsletterSubscriber, Long> {
    Optional<NewsletterSubscriber> findByEmail(String email);
    List<NewsletterSubscriber> findByActive(boolean active);
    boolean existsByEmail(String email);
}