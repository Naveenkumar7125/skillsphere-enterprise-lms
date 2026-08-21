package com.skillsphere.notification.entity;

import java.time.LocalDateTime;

import com.skillsphere.auth.entity.User;
import com.skillsphere.notification.enums.NotificationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="notifications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Notification {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) 
    private Long id;
    
    @ManyToOne(fetch=FetchType.LAZY, optional=false) 
    @JoinColumn(name="user_id", nullable=false) 
    private User user;
    
    @Enumerated(EnumType.STRING) 
    @Column(nullable=false,length=40) 
    private NotificationType type;
    
    @Column(nullable=false,length=200) 
    private String title;
    
    @Column(nullable=false,columnDefinition="TEXT") 
    private String message;
    
    @Column(name="is_read",nullable=false) 
    private Boolean isRead = false;
    
    private LocalDateTime createdAt;
    
    @PrePersist 
    protected void onCreate(){createdAt=LocalDateTime.now();}
}
