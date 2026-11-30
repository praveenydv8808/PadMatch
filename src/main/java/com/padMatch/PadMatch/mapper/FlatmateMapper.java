package com.padMatch.PadMatch.mapper;

import com.padMatch.PadMatch.dto.request.FlatmateRequest;
import com.padMatch.PadMatch.dto.response.FlatmateResponse;
import com.padMatch.PadMatch.entity.Flatmate;

public final class FlatmateMapper {

    private FlatmateMapper() {
    }

    public static Flatmate toEntity(FlatmateRequest request) {
        if (request == null) {
            return null;
        }
        Flatmate flatmate = new Flatmate();
        flatmate.setName(request.getName());
        flatmate.setEmail(request.getEmail());
        flatmate.setPhoneNumber(request.getPhoneNumber());
        return flatmate;
    }

    public static FlatmateResponse toResponse(Flatmate flatmate) {
        FlatmateResponse response = new FlatmateResponse();
        response.setId(flatmate.getId());
        response.setName(flatmate.getName());
        response.setEmail(flatmate.getEmail());
        response.setPhoneNumber(flatmate.getPhoneNumber());
        return response;
    }
}