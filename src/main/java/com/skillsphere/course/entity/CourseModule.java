package com.skillsphere.course.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "course_modules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseModule {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "course_id", nullable = false)
	private Course course;
	@Column(nullable = false, length = 150)
	private String name;
	@Column(columnDefinition = "TEXT")
	private String description;
	@Column(name = "order_number")
	private Integer orderNumber;
}