package com.dally.ofm_burundi_rwanda.repository;

import com.dally.ofm_burundi_rwanda.entity.Blog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    List<Blog> findByCategory(String category);
    List<Blog> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
    List<Blog> findByTitleContainingIgnoreCase(String title);

    // Updated query - removed JOIN FETCH for multiple collections
    @Query("SELECT b FROM Blog b WHERE b.id = ?1")
    Optional<Blog> findByIdWithDetails(Long id);

    @Query(value = "SELECT b FROM Blog b ORDER BY b.createdAt DESC")
    List<Blog> findAllWithLimit(Pageable pageable);
}