package com.keshav.authService.rbac.repository;

import com.keshav.authService.rbac.entity.UserRole;
import com.keshav.authService.rbac.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository
        extends JpaRepository<UserRole, UserRoleId> {
}