package com.skillsphere.auth.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="trainers", uniqueConstraints=@UniqueConstraint(name="uk_trainer_user", columnNames="user_id"))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Trainer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="user_id", nullable=false, unique=true)
    private User user;
}