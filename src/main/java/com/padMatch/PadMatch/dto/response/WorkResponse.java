package com.padMatch.PadMatch.dto.response;

import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.entity.enums.WorkType;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class WorkResponse {

    private Long id;
    private String title;
    private String description;
    private WorkType type;
    private WorkStatus status;
    private LocalDate dueDate;
    private LocalDateTime completedAt;
    private Long assignedToId;
    private String assignedToName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public WorkType getType() { return type; }
    public void setType(WorkType type) { this.type = type; }

    public WorkStatus getStatus() { return status; }
    public void setStatus(WorkStatus status) { this.status = status; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public Long getAssignedToId() { return assignedToId; }
    public void setAssignedToId(Long assignedToId) { this.assignedToId = assignedToId; }

    public String getAssignedToName() { return assignedToName; }
    public void setAssignedToName(String assignedToName) { this.assignedToName = assignedToName; }
}