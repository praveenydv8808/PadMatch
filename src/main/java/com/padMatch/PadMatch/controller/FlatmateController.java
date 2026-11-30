package com.padMatch.PadMatch.controller;

import com.padMatch.PadMatch.dto.request.FlatmateRequest;
import com.padMatch.PadMatch.service.FlatmateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/flatmate")
public class FlatmateController {

    private final FlatmateService flatmateService;

    public FlatmateController(FlatmateService flatmateService) {
        this.flatmateService = flatmateService;
    }

    @PostMapping
    public ResponseEntity<?> addFlatmate(@Valid @RequestBody FlatmateRequest request) {
        return new ResponseEntity<>(flatmateService.addFlatmate(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getFlatmate(@PathVariable Long id) {
        return ResponseEntity.ok(flatmateService.getFlatmateById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFlatmate(@PathVariable Long id,
                                            @Valid @RequestBody FlatmateRequest request) {
        return ResponseEntity.ok(flatmateService.updateFlatmate(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlatmate(@PathVariable Long id) {
        flatmateService.deleteFlatmate(id);
        return ResponseEntity.noContent().build();
    }
}
