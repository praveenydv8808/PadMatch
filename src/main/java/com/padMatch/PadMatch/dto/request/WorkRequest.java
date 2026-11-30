package com.padMatch.PadMatch.dto.request;

import com.padMatch.PadMatch.entity.enums.WorkType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class WorkRequest {

    @NotBlank
    private String title;
    private String description;
    @NotNull
    private WorkType type;
    @NotNull
    private LocalDate dueDate;

    public WorkRequest() {
    }

    public WorkRequest(String title, String description, WorkType type, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.type = type;
        this.dueDate = dueDate;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public WorkType getType() { return type; }
    public void setType(WorkType type) { this.type = type; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
