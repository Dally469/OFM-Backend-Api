package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.entity.Friar;
import com.dally.ofm_burundi_rwanda.service.FriarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/friars")
public class FriarController {

    private final FriarService friarService;

    @Autowired
    public FriarController(FriarService friarService) {
        this.friarService = friarService;
    }

    // ============================================
    // GET ENDPOINTS - Retrieve Friars
    // ============================================

    /**
     * Get all friars as a flat list
     * GET /api/friars
     */
    @GetMapping
    public ResponseEntity<List<Friar>> getAllFriars() {
        List<Friar> friars = friarService.getAllFriars();
        return ResponseEntity.ok(friars);
    }

    /**
     * Get all friars grouped by role type
     * GET /api/friars/grouped
     */
    @GetMapping("/grouped")
    public ResponseEntity<Map<String, List<Friar>>> getAllFriarsGroupedByRole() {
        Map<String, List<Friar>> groupedFriars = friarService.getAllFriarsGroupedByRole();
        return ResponseEntity.ok(groupedFriars);
    }

    /**
     * Get all friars grouped by role with custom ordering
     * GET /api/friars/grouped/ordered
     */
    @GetMapping("/grouped/ordered")
    public ResponseEntity<Map<String, List<Friar>>> getAllFriarsGroupedByRoleOrdered() {
        Map<String, List<Friar>> groupedFriars = friarService.getAllFriarsGroupedByRoleWithCustomOrder();
        return ResponseEntity.ok(groupedFriars);
    }

    /**
     * Get friars by specific role type
     * GET /api/friars/role/{roleType}
     */
    @GetMapping("/role/{roleType}")
    public ResponseEntity<List<Friar>> getFriarsByRole(@PathVariable String roleType) {
        List<Friar> friars = friarService.getFriarsByRole(roleType);
        return ResponseEntity.ok(friars);
    }

    /**
     * Get friars by multiple role types
     * GET /api/friars/roles?types=custos,vicar,councillors
     */
    @GetMapping("/roles")
    public ResponseEntity<List<Friar>> getFriarsByRoles(@RequestParam List<String> types) {
        List<Friar> friars = friarService.getFriarsByRoles(types);
        return ResponseEntity.ok(friars);
    }

    /**
     * Get a single friar by ID
     * GET /api/friars/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Friar> getFriarById(@PathVariable Long id) {
        return friarService.getFriarById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get all roles/positions for a specific friar by name
     * GET /api/friars/by-name/{name}
     */
    @GetMapping("/by-name/{name}")
    public ResponseEntity<List<Friar>> getFriarByName(@PathVariable String name) {
        List<Friar> friars = friarService.getFriarByName(name);
        if (friars.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(friars);
    }

    /**
     * Search friars by partial name match
     * GET /api/friars/search?q=jean
     */
    @GetMapping("/search")
    public ResponseEntity<List<Friar>> searchFriars(@RequestParam String q) {
        List<Friar> friars = friarService.searchFriars(q);
        return ResponseEntity.ok(friars);
    }

    // ============================================
    // ADMINISTRATIVE ENDPOINTS
    // ============================================

    /**
     * Get administrative roles (secretary, bursar, secretariat)
     * GET /api/friars/administration
     */
    @GetMapping("/administration")
    public ResponseEntity<Map<String, List<Friar>>> getAdministrativeRoles() {
        Map<String, List<Friar>> adminRoles = friarService.getAdministrativeRoles();
        return ResponseEntity.ok(adminRoles);
    }

    /**
     * Get leadership roles (custos, vicar, councillors)
     * GET /api/friars/leadership
     */
    @GetMapping("/leadership")
    public ResponseEntity<Map<String, List<Friar>>> getLeadershipRoles() {
        Map<String, List<Friar>> leadershipRoles = friarService.getLeadershipRoles();
        return ResponseEntity.ok(leadershipRoles);
    }

    // ============================================
    // METADATA ENDPOINTS
    // ============================================

    /**
     * Get all available role types
     * GET /api/friars/meta/role-types
     */
    @GetMapping("/meta/role-types")
    public ResponseEntity<List<String>> getAllRoleTypes() {
        List<String> roleTypes = friarService.getAllRoleTypes();
        return ResponseEntity.ok(roleTypes);
    }

    /**
     * Get all unique friar names
     * GET /api/friars/meta/names
     */
    @GetMapping("/meta/names")
    public ResponseEntity<List<String>> getAllUniqueFriarNames() {
        List<String> names = friarService.getAllUniqueFriarNames();
        return ResponseEntity.ok(names);
    }

    /**
     * Get statistics about friars by role
     * GET /api/friars/meta/statistics
     */
    @GetMapping("/meta/statistics")
    public ResponseEntity<Map<String, Long>> getRoleStatistics() {
        Map<String, Long> statistics = friarService.getRoleStatistics();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Get total count of all friar records (including duplicates)
     * GET /api/friars/meta/count/total
     */
    @GetMapping("/meta/count/total")
    public ResponseEntity<Map<String, Long>> getTotalCount() {
        long count = friarService.getTotalFriarCount();
        return ResponseEntity.ok(Map.of("totalCount", count));
    }

    /**
     * Get count of unique friars (by name)
     * GET /api/friars/meta/count/unique
     */
    @GetMapping("/meta/count/unique")
    public ResponseEntity<Map<String, Long>> getUniqueCount() {
        long count = friarService.getUniqueFriarCount();
        return ResponseEntity.ok(Map.of("uniqueCount", count));
    }

    /**
     * Check if a friar exists with specific name and role
     * GET /api/friars/exists?name=John&role=custos
     */
    @GetMapping("/exists")
    public ResponseEntity<Map<String, Boolean>> checkFriarExists(
            @RequestParam String name,
            @RequestParam String role) {
        boolean exists = friarService.friarExistsByNameAndRole(name, role);
        return ResponseEntity.ok(Map.of("exists", exists));
    }

    // ============================================
    // POST ENDPOINTS - Create Friars
    // ============================================

    /**
     * Create a single friar
     * POST /api/friars
     */
    @PostMapping
    public ResponseEntity<Friar> createFriar(@RequestBody Friar friar) {
        try {
            Friar createdFriar = friarService.createFriar(friar);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdFriar);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Create multiple friars at once
     * POST /api/friars/batch
     */
    @PostMapping("/batch")
    public ResponseEntity<List<Friar>> createFriars(@RequestBody List<Friar> friars) {
        try {
            List<Friar> createdFriars = friarService.createFriars(friars);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdFriars);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // ============================================
    // PUT ENDPOINTS - Update Friars
    // ============================================

    /**
     * Update a friar by ID
     * PUT /api/friars/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Friar> updateFriar(
            @PathVariable Long id,
            @RequestBody Friar friarDetails) {
        try {
            Friar updatedFriar = friarService.updateFriar(id, friarDetails);
            return ResponseEntity.ok(updatedFriar);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ============================================
    // DELETE ENDPOINTS - Remove Friars
    // ============================================

    /**
     * Delete a friar by ID
     * DELETE /api/friars/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteFriar(@PathVariable Long id) {
        try {
            friarService.deleteFriar(id);
            return ResponseEntity.ok(Map.of("message", "Friar deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Delete all friars with a specific role type
     * DELETE /api/friars/role/{roleType}
     */
    @DeleteMapping("/role/{roleType}")
    public ResponseEntity<Map<String, String>> deleteFriarsByRole(@PathVariable String roleType) {
        try {
            friarService.deleteFriarsByRole(roleType);
            return ResponseEntity.ok(Map.of(
                    "message", "All friars with role '" + roleType + "' deleted successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to delete friars"));
        }
    }

    // ============================================
    // EXCEPTION HANDLER
    // ============================================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "error", "An error occurred",
                        "message", e.getMessage()
                ));
    }
}