package com.copmap.patrol_service.domain.entity;

import jakarta.persistence.*;


import java.time.LocalDateTime;
@Entity
@Table(name = "patrol_events")
public class PatrolEvent {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patrol_id")
    private Patrol patrol;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private PatrolEventType eventType;

    @ManyToOne(optional = false)
    @JoinColumn(name = "triggered_by")
    private User triggeredBy;

    @Column(name = "event_time", nullable = false)
    private LocalDateTime eventTime;

    @Column(length = 500)
    private String notes;

















    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public PatrolEventType getEventType() {
        return eventType;
    }

    public void setEventType(PatrolEventType eventType) {
        this.eventType = eventType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Patrol getPatrol() {
        return patrol;
    }

    public void setPatrol(Patrol patrol) {
        this.patrol = patrol;
    }

    public User getTriggeredBy() {
        return triggeredBy;
    }

    public void setTriggeredBy(User triggeredBy) {
        this.triggeredBy = triggeredBy;
    }
}
