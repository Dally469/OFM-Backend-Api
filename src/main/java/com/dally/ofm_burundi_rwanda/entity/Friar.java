package com.dally.ofm_burundi_rwanda.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "friars")
public class Friar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String image;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String title;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "friar_details",
            joinColumns = @JoinColumn(name = "friar_id"))
    @Column(name = "detail_value", columnDefinition = "TEXT")
    @OrderColumn(name = "detail_order") // This maintains the order of details
    private List<String> details = new ArrayList<>();

    @Column(name = "role_type")
    private String roleType; // e.g., "custos", "vicar", "councillors", etc.

    @Column(name = "display_order")
    private Integer displayOrder;

    // Constructors
    public Friar() {
    }

    public Friar(String name, String image, String title, String roleType, Integer displayOrder, List<String> details) {
        this.name = name;
        this.image = image;
        this.title = title;
        this.roleType = roleType;
        this.displayOrder = displayOrder;
        this.details = details != null ? new ArrayList<>(details) : new ArrayList<>();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getDetails() {
        return details;
    }

    public void setDetails(List<String> details) {
        this.details = details != null ? details : new ArrayList<>();
    }

    public String getRoleType() {
        return roleType;
    }

    public void setRoleType(String roleType) {
        this.roleType = roleType;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    @Override
    public String toString() {
        return "Friar{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", roleType='" + roleType + '\'' +
                ", displayOrder=" + displayOrder +
                '}';
    }
}