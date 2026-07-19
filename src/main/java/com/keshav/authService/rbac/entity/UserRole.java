package com.keshav.authService.rbac.entity;

import com.keshav.authService.user.entity.User;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "user_roles")
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    @Column(name = "assigned_at", nullable = false, updatable = false)
    private Instant assignedAt;

    public static UserRole assign(User user, Role role) {
        UserRole userRole = new UserRole();

        userRole.user = user;
        userRole.role = role;
        userRole.id = new UserRoleId(user.getId(), role.getId());
        userRole.assignedAt = Instant.now();

        return userRole;
    }
}