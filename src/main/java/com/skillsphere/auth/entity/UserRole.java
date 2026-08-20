package com.skillsphere.auth.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_roles",
       uniqueConstraints=@UniqueConstraint(name="uk_user_role", columnNames={"user_id","role_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UserRole {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="role_id", nullable=false)
    private Role role;
}