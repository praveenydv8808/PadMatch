package com.padMatch.PadMatch.controller;

import com.padMatch.PadMatch.dto.request.AssignWorkRequest;
import com.padMatch.PadMatch.dto.request.WorkRequest;
import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.entity.enums.WorkType;
import com.padMatch.PadMatch.service.WorkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/work")
public class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @PostMapping
    public ResponseEntity<?> addWork(@Valid @RequestBody WorkRequest request) {
        return new ResponseEntity<>(workService.addWork(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getWork(@PathVariable Long id) {
        return ResponseEntity.ok(workService.getWorkById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllWorks(@RequestParam(required = false) WorkStatus status,
                                         @RequestParam(required = false) WorkType type,
                                         @RequestParam(required = false) Long flatmateId) {
        return ResponseEntity.ok(workService.getWorks(status, type, flatmateId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateWork(@PathVariable Long id,
                                        @Valid @RequestBody WorkRequest request) {
        return ResponseEntity.ok(workService.updateWork(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWork(@PathVariable Long id) {
        workService.deleteWork(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<?> assignWork(@PathVariable Long id,
                                        @Valid @RequestBody AssignWorkRequest request) {
        return ResponseEntity.ok(workService.assignWork(id, request.getFlatmateId()));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<?> completeWork(@PathVariable Long id) {
        return ResponseEntity.ok(workService.completeWork(id));
    }
}