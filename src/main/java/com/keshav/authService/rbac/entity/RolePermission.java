package com.keshav.authService.rbac.entity;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "role_permissions")
public class RolePermission {

    @EmbeddedId
    private RolePermissionId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("permissionId")
    @JoinColumn(name = "permission_id")
    private Permission permission;

    public static RolePermission create(Role role, Permission permission) {

        RolePermission rolePermission = new RolePermission();

        rolePermission.role = role;
        rolePermission.permission = permission;
        rolePermission.id = new RolePermissionId(
                role.getId(),
                permission.getId()
        );

        return rolePermission;
    }
}