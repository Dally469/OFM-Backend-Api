package com.dally.ofm_burundi_rwanda.repository;

import com.dally.ofm_burundi_rwanda.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    // You can add custom query methods here if needed
}