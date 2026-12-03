package com.dally.ofm_burundi_rwanda.repository;


 import com.dally.ofm_burundi_rwanda.entity.ContactSubmission;
 import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactSubmissionRepository extends JpaRepository<ContactSubmission, Long> {
    List<ContactSubmission> findByRespondedFalse();
    List<ContactSubmission> findByEmailContaining(String email);
}