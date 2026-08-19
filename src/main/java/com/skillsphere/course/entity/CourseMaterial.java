package com.skillsphere.course.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="course_materials")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CourseMaterial {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="topic_id", nullable=false)
    private Topic topic;
    @Column(nullable=false, length=200) private String title;
    @Column(name="file_path", length=500) private String filePath;
    @Column(length=50) private String type;
    private String description;
}