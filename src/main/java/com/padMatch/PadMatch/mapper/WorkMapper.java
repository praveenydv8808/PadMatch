package com.padMatch.PadMatch.mapper;

import com.padMatch.PadMatch.dto.request.WorkRequest;
import com.padMatch.PadMatch.dto.response.WorkResponse;
import com.padMatch.PadMatch.entity.Work;

public final class WorkMapper {

    private WorkMapper() {
    }

    public static Work toEntity(WorkRequest request) {
        Work work = new Work();
        updateEntity(work, request);
        return work;
    }

    public static void updateEntity(Work work, WorkRequest request) {
        work.setTitle(request.getTitle());
        work.setDescription(request.getDescription());
        work.setType(request.getType());
        work.setDueDate(request.getDueDate());
    }

    public static WorkResponse toResponse(Work work) {
        WorkResponse response = new WorkResponse();
        response.setId(work.getId());
        response.setTitle(work.getTitle());
        response.setDescription(work.getDescription());
        response.setType(work.getType());
        response.setStatus(work.getStatus());
        response.setDueDate(work.getDueDate());
        response.setCompletedAt(work.getCompletedAt());
        if (work.getAssignedTo() != null) {
            response.setAssignedToId(work.getAssignedTo().getId());
            response.setAssignedToName(work.getAssignedTo().getName());
        }
        return response;
    }
}