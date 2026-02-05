package com.copmap.patrol_service.domain.entity;

import jakarta.persistence.*;
import com.copmap.patrol_service.domain.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "patrol_assignments",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"patrol_id", "officer_id"})
        }
)
public class PatrolAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patrol_id")
    private Patrol patrol;

    @ManyToOne(optional = false)
    @JoinColumn(name = "officer_id")
    private User officer;

    @Column(name = "assigned_at", nullable = false)
    private LocalDateTime assignedAt;

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getOfficer() {
        return officer;
    }

    public void setOfficer(User officer) {
        this.officer = officer;
    }

    public Patrol getPatrol() {
        return patrol;
    }

    public void setPatrol(Patrol patrol) {
        this.patrol = patrol;
    }
}
