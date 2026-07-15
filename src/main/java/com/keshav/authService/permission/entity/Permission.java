package com.keshav.authService.permission.entity;

import com.keshav.authService.common.entity.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "permissions")
public class Permission extends AuditableEntity {

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 255)
    private String description;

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