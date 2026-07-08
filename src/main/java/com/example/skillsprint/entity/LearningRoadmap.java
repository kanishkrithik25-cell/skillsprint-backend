package com.example.skillsprint.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "study_deck")
public class LearningRoadmap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer capacity;

    @Column(nullable = false)
    private String mentorName;

    @OneToMany(mappedBy = "roadmap",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<RoadmapMilestone> milestones;

    public LearningRoadmap() {
    }

    public LearningRoadmap(Long id, String title, String description,
                           Integer capacity, String mentorName) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.mentorName = mentorName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getMentorName() {
        return mentorName;
    }

    public void setMentorName(String mentorName) {
        this.mentorName = mentorName;
    }

    public List<RoadmapMilestone> getMilestones() {
        return milestones;
    }

    public void setMilestones(List<RoadmapMilestone> milestones) {
        this.milestones = milestones;
    }
}