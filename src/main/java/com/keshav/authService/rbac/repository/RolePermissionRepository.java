package com.keshav.authService.rbac.repository;

import com.keshav.authService.rbac.entity.RolePermission;
import com.keshav.authService.rbac.entity.RolePermissionId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolePermissionRepository
        extends JpaRepository<RolePermission, RolePermissionId> {
}