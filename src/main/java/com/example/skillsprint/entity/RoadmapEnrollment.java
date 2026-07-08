package com.example.skillsprint.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "retention_metric")
public class RoadmapEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double easeFactor;

    private Integer intervalDays;

    private LocalDateTime nextReviewDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private SprintAccount user;

    @ManyToOne
    @JoinColumn(name = "card_id")
    private RoadmapMilestone milestone;

    public RoadmapEnrollment() {
    }

    public Long getId() {
        return id;
    }

    public Double getEaseFactor() {
        return easeFactor;
    }

    public void setEaseFactor(Double easeFactor) {
        this.easeFactor = easeFactor;
    }

    public Integer getIntervalDays() {
        return intervalDays;
    }

    public void setIntervalDays(Integer intervalDays) {
        this.intervalDays = intervalDays;
    }

    public LocalDateTime getNextReviewDate() {
        return nextReviewDate;
    }

    public void setNextReviewDate(LocalDateTime nextReviewDate) {
        this.nextReviewDate = nextReviewDate;
    }

    public SprintAccount getUser() {
        return user;
    }

    public void setUser(SprintAccount user) {
        this.user = user;
    }

    public RoadmapMilestone getMilestone() {
        return milestone;
    }

    public void setMilestone(RoadmapMilestone milestone) {
        this.milestone = milestone;
    }
}
