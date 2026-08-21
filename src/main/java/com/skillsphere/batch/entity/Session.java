package com.skillsphere.batch.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity
@Table(name="sessions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Session {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="batch_id", nullable=false) private Batch batch;
    @Column(nullable=false,length=150) private String title;
    @Column(columnDefinition="TEXT") private String description;
    private LocalDate sessionDate;
    private LocalTime startTime;
    private LocalTime endTime;
    @Column(length=30) private String status;
}