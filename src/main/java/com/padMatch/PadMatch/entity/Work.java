package com.padMatch.PadMatch.entity;

import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.entity.enums.WorkType;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "works")
public class Work {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkStatus status = WorkStatus.PENDING;

    private LocalDate dueDate;

    private LocalDateTime completedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flatmate_id")
    private Flatmate assignedTo;

    public Work() {
    }

    public Work(String title, String description, WorkType type, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.type = type;
        this.dueDate = dueDate;
    }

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

    public Flatmate getAssignedTo() { return assignedTo; }
    public void setAssignedTo(Flatmate assignedTo) { this.assignedTo = assignedTo; }
}