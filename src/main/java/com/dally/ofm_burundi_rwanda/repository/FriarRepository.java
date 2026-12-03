package com.dally.ofm_burundi_rwanda.repository;

import com.dally.ofm_burundi_rwanda.entity.Friar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FriarRepository extends JpaRepository<Friar, Long> {

    /**
     * Find all friars with a specific role type, ordered by display order
     */
    List<Friar> findByRoleTypeOrderByDisplayOrderAsc(String roleType);

    /**
     * Find all friars ordered by role type and display order
     */
    List<Friar> findAllByOrderByRoleTypeAscDisplayOrderAsc();

    /**
     * Find a friar by name (case-insensitive)
     */
    Optional<Friar> findByNameIgnoreCase(String name);

    /**
     * Find all friars by name across all roles (handles duplicates)
     */
    List<Friar> findByNameIgnoreCaseOrderByRoleTypeAsc(String name);

    /**
     * Find friars by multiple role types
     */
    List<Friar> findByRoleTypeInOrderByRoleTypeAscDisplayOrderAsc(List<String> roleTypes);

    /**
     * Check if a friar exists with a specific name and role type
     */
    boolean existsByNameAndRoleType(String name, String roleType);

    /**
     * Count friars by role type
     */
    long countByRoleType(String roleType);

    /**
     * Get distinct role types available in the database
     */
    @Query("SELECT DISTINCT f.roleType FROM Friar f ORDER BY f.roleType")
    List<String> findDistinctRoleTypes();

    /**
     * Find friars whose names contain the search term (case-insensitive)
     */
    @Query("SELECT f FROM Friar f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) ORDER BY f.roleType, f.displayOrder")
    List<Friar> searchByName(@Param("searchTerm") String searchTerm);

    /**
     * Get all unique friar names (to handle duplicates across roles)
     */
    @Query("SELECT DISTINCT f.name FROM Friar f ORDER BY f.name")
    List<String> findDistinctFriarNames();

    /**
     * Find the maximum display order for a given role type
     */
    @Query("SELECT MAX(f.displayOrder) FROM Friar f WHERE f.roleType = :roleType")
    Optional<Integer> findMaxDisplayOrderByRoleType(@Param("roleType") String roleType);
}
