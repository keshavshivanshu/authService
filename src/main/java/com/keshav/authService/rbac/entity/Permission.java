package com.keshav.authService.rbac.entity;

import com.keshav.authService.common.entity.AuditableEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "permissions")
public class Permission extends AuditableEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

    @OneToMany(
            mappedBy = "permission",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private final Set<RolePermission> rolePermissions = new HashSet<>();

    public static Permission create(String name, String description) {
        Permission permission = new Permission();
        permission.name = name;
        permission.description = description;
        return permission;
    }

    public void updateDescription(String description) {
        this.description = description;
    }
}