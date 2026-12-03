package com.dally.ofm_burundi_rwanda.service;


import com.dally.ofm_burundi_rwanda.entity.Friar;
import com.dally.ofm_burundi_rwanda.repository.FriarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class FriarService {

    private final FriarRepository friarRepository;

    @Autowired
    public FriarService(FriarRepository friarRepository) {
        this.friarRepository = friarRepository;
    }

    /**
     * Get all friars grouped by their role type
     * @return Map where key is the role type and value is the list of friars in that role
     */
    public Map<String, List<Friar>> getAllFriarsGroupedByRole() {
        List<Friar> allFriars = friarRepository.findAllByOrderByRoleTypeAscDisplayOrderAsc();

        return allFriars.stream()
                .collect(Collectors.groupingBy(
                        Friar::getRoleType,
                        LinkedHashMap::new, // Preserve insertion order
                        Collectors.toList()
                ));
    }

    /**
     * Get friars grouped by custom role type order
     */
    public Map<String, List<Friar>> getAllFriarsGroupedByRoleWithCustomOrder() {
        List<Friar> allFriars = friarRepository.findAllByOrderByRoleTypeAscDisplayOrderAsc();

        // Define custom order for role types
        List<String> roleOrder = Arrays.asList(
                "custos", "vicar", "councillors", "secretary", "bursar",
                "secretariat", "formation", "justicePeace", "pastoralCare",
                "safeguarding", "ofsYoufra", "other", "novice"
        );

        Map<String, List<Friar>> groupedFriars = new LinkedHashMap<>();

        // Add groups in custom order
        for (String role : roleOrder) {
            List<Friar> friarsInRole = allFriars.stream()
                    .filter(f -> role.equals(f.getRoleType()))
                    .collect(Collectors.toList());

            if (!friarsInRole.isEmpty()) {
                groupedFriars.put(role, friarsInRole);
            }
        }

        // Add any remaining roles not in the custom order
        allFriars.stream()
                .map(Friar::getRoleType)
                .distinct()
                .filter(role -> !roleOrder.contains(role))
                .forEach(role -> {
                    List<Friar> friarsInRole = allFriars.stream()
                            .filter(f -> role.equals(f.getRoleType()))
                            .collect(Collectors.toList());
                    groupedFriars.put(role, friarsInRole);
                });

        return groupedFriars;
    }

    /**
     * Get all friars as a flat list, ordered by role type and display order
     */
    public List<Friar> getAllFriars() {
        return friarRepository.findAllByOrderByRoleTypeAscDisplayOrderAsc();
    }

    /**
     * Get friars by specific role type
     */
    public List<Friar> getFriarsByRole(String roleType) {
        return friarRepository.findByRoleTypeOrderByDisplayOrderAsc(roleType);
    }

    /**
     * Get friars by multiple role types
     */
    public List<Friar> getFriarsByRoles(List<String> roleTypes) {
        return friarRepository.findByRoleTypeInOrderByRoleTypeAscDisplayOrderAsc(roleTypes);
    }

    /**
     * Get all roles where a specific friar appears (by name)
     */
    public List<Friar> getFriarByName(String name) {
        return friarRepository.findByNameIgnoreCaseOrderByRoleTypeAsc(name);
    }

    /**
     * Get all unique friar names (handling duplicates across roles)
     */
    public List<String> getAllUniqueFriarNames() {
        return friarRepository.findDistinctFriarNames();
    }

    /**
     * Get all available role types
     */
    public List<String> getAllRoleTypes() {
        return friarRepository.findDistinctRoleTypes();
    }

    /**
     * Get role statistics
     */
    public Map<String, Long> getRoleStatistics() {
        List<String> roleTypes = friarRepository.findDistinctRoleTypes();
        Map<String, Long> statistics = new LinkedHashMap<>();

        for (String roleType : roleTypes) {
            long count = friarRepository.countByRoleType(roleType);
            statistics.put(roleType, count);
        }

        return statistics;
    }

    /**
     * Search friars by name
     */
    public List<Friar> searchFriars(String searchTerm) {
        return friarRepository.searchByName(searchTerm);
    }

    /**
     * Get a single friar by ID
     */
    public Optional<Friar> getFriarById(Long id) {
        return friarRepository.findById(id);
    }

    /**
     * Check if a friar with specific name and role already exists
     */
    public boolean friarExistsByNameAndRole(String name, String roleType) {
        return friarRepository.existsByNameAndRoleType(name, roleType);
    }

    /**
     * Create a new friar
     */
    public Friar createFriar(Friar friar) {
        // Auto-assign display order if not set
        if (friar.getDisplayOrder() == null) {
            Integer maxOrder = friarRepository.findMaxDisplayOrderByRoleType(friar.getRoleType())
                    .orElse(0);
            friar.setDisplayOrder(maxOrder + 1);
        }
        return friarRepository.save(friar);
    }

    /**
     * Create multiple friars at once
     */
    public List<Friar> createFriars(List<Friar> friars) {
        return friarRepository.saveAll(friars);
    }

    /**
     * Update an existing friar
     */
    public Friar updateFriar(Long id, Friar friarDetails) {
        return friarRepository.findById(id)
                .map(friar -> {
                    friar.setName(friarDetails.getName());
                    friar.setImage(friarDetails.getImage());
                    friar.setTitle(friarDetails.getTitle());
                    friar.setDetails(friarDetails.getDetails());
                    friar.setRoleType(friarDetails.getRoleType());
                    friar.setDisplayOrder(friarDetails.getDisplayOrder());
                    return friarRepository.save(friar);
                })
                .orElseThrow(() -> new RuntimeException("Friar not found with id: " + id));
    }

    /**
     * Delete a friar by ID
     */
    public void deleteFriar(Long id) {
        if (!friarRepository.existsById(id)) {
            throw new RuntimeException("Friar not found with id: " + id);
        }
        friarRepository.deleteById(id);
    }

    /**
     * Delete all friars with a specific role type
     */
    public void deleteFriarsByRole(String roleType) {
        List<Friar> friars = friarRepository.findByRoleTypeOrderByDisplayOrderAsc(roleType);
        friarRepository.deleteAll(friars);
    }

    /**
     * Get administrative roles (secretary, bursar, secretariat)
     */
    public Map<String, List<Friar>> getAdministrativeRoles() {
        List<String> adminRoles = Arrays.asList("secretary", "bursar", "secretariat");
        List<Friar> adminFriars = friarRepository.findByRoleTypeInOrderByRoleTypeAscDisplayOrderAsc(adminRoles);

        return adminFriars.stream()
                .collect(Collectors.groupingBy(
                        Friar::getRoleType,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));
    }

    /**
     * Get leadership roles (custos, vicar, councillors)
     */
    public Map<String, List<Friar>> getLeadershipRoles() {
        List<String> leadershipRoles = Arrays.asList("custos", "vicar", "councillors");
        List<Friar> leadershipFriars = friarRepository.findByRoleTypeInOrderByRoleTypeAscDisplayOrderAsc(leadershipRoles);

        return leadershipFriars.stream()
                .collect(Collectors.groupingBy(
                        Friar::getRoleType,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));
    }

    /**
     * Get total count of all friars (including duplicates across roles)
     */
    public long getTotalFriarCount() {
        return friarRepository.count();
    }

    /**
     * Get count of unique friars (by name)
     */
    public long getUniqueFriarCount() {
        return friarRepository.findDistinctFriarNames().size();
    }
}