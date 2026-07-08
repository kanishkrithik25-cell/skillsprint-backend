package com.example.skillsprint.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "flashcard")
public class RoadmapMilestone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String frontContent;

    private String backContent;

    @ManyToOne
    @JoinColumn(name = "deck_id")
    private LearningRoadmap roadmap;

    public RoadmapMilestone() {
    }

    public RoadmapMilestone(Long id, String frontContent,
                            String backContent,
                            LearningRoadmap roadmap) {
        this.id = id;
        this.frontContent = frontContent;
        this.backContent = backContent;
        this.roadmap = roadmap;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFrontContent() {
        return frontContent;
    }

    public void setFrontContent(String frontContent) {
        this.frontContent = frontContent;
    }

    public String getBackContent() {
        return backContent;
    }

    public void setBackContent(String backContent) {
        this.backContent = backContent;
    }

    public LearningRoadmap getRoadmap() {
        return roadmap;
    }

    public void setRoadmap(LearningRoadmap roadmap) {
        this.roadmap = roadmap;
    }
}