package com.padMatch.PadMatch.dto.request;

import jakarta.validation.constraints.NotNull;

public class AssignWorkRequest {

    @NotNull
    private Long flatmateId;

    public AssignWorkRequest() {
    }

    public Long getFlatmateId() { return flatmateId; }
    public void setFlatmateId(Long flatmateId) { this.flatmateId = flatmateId; }
}