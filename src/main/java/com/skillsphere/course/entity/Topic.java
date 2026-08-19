package com.skillsphere.course.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="topics")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Topic {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="module_id", nullable=false)
    private CourseModule courseModule;
    @Column(nullable=false, length=150) private String name;
    @Column(columnDefinition="TEXT") private String description;
    @Column(name="order_number") private Integer orderNumber;
}