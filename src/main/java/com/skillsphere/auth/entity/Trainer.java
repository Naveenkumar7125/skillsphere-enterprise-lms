package com.skillsphere.auth.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "trainers",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_trainer_user",
            columnNames = "user_id"
        )
    }
)
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "user_id",
        nullable = false,
        unique = true
    )
    private User user;

    public Trainer() {
    }

    public Trainer(Long id, User user) {
        this.id = id;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}