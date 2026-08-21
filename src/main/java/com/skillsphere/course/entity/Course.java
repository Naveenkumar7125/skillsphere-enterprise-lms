package com.skillsphere.course.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, length = 150)
	private String name;
	@Column(columnDefinition = "TEXT")
	private String description;
	private Integer duration;
	@Column(precision = 12, scale = 2)
	private BigDecimal fee;
	@Column(columnDefinition = "TEXT")
	private String prerequisites;
	@Column(name = "learning_objectives", columnDefinition = "TEXT")
	private String learningObjectives;
	@Column(length = 30)
	private String status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}