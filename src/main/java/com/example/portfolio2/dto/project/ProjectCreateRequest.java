package com.example.portfolio2.dto.project;

public class ProjectCreateRequest {
    private String title;
    private String description;

    public ProjectCreateRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
