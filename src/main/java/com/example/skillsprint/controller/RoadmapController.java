package com.example.skillsprint.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RoadmapController {

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse("UP", "SkillSprint backend is running");
    }

    @GetMapping("/roadmaps")
    public List<RoadmapResponse> roadmaps() {
        return List.of(
                new RoadmapResponse(
                        1L,
                        "Java Backend Sprint",
                        "Build Spring Boot APIs, validation, and deployment basics.",
                        28,
                        "Aarav Mehta",
                        List.of("Spring Boot setup", "REST endpoints", "Project deployment")),
                new RoadmapResponse(
                        2L,
                        "Frontend Launch Sprint",
                        "Learn responsive UI, API calls, and clean dashboard patterns.",
                        24,
                        "Nisha Rao",
                        List.of("HTML and CSS polish", "JavaScript fetch", "Backend connection")),
                new RoadmapResponse(
                        3L,
                        "Data Skills Sprint",
                        "Practice SQL foundations and practical analytics workflows.",
                        18,
                        "Kabir Sen",
                        List.of("Database basics", "Queries and joins", "Insight dashboard")));
    }

    public record HealthResponse(String status, String message) {
    }

    public record RoadmapResponse(
            Long id,
            String title,
            String description,
            Integer capacity,
            String mentorName,
            List<String> milestones) {
    }
}

