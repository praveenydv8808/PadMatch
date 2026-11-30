package com.padMatch.PadMatch.service;

import com.padMatch.PadMatch.dto.request.WorkRequest;
import com.padMatch.PadMatch.dto.response.WorkResponse;
import com.padMatch.PadMatch.entity.Flatmate;
import com.padMatch.PadMatch.entity.Work;
import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.entity.enums.WorkType;
import com.padMatch.PadMatch.exception.FlatmateNotFoundException;
import com.padMatch.PadMatch.exception.InvalidWorkOperationException;
import com.padMatch.PadMatch.exception.WorkNotFoundException;
import com.padMatch.PadMatch.mapper.WorkMapper;
import com.padMatch.PadMatch.repository.FlatmateRepository;
import com.padMatch.PadMatch.repository.WorkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WorkService {

    private final WorkRepository workRepository;
    private final FlatmateRepository flatmateRepository;

    public WorkService(WorkRepository workRepository, FlatmateRepository flatmateRepository) {
        this.workRepository = workRepository;
        this.flatmateRepository = flatmateRepository;
    }
    // this is a dummy change

    @Transactional
    public String addWork(WorkRequest request) {
        Work work = workRepository.save(WorkMapper.toEntity(request));
        return "Work ID: " + work.getId();
    }

    @Transactional(readOnly = true)
    public WorkResponse getWorkById(Long id) {
        return WorkMapper.toResponse(findWork(id));
    }

    @Transactional(readOnly = true)
    public List<WorkResponse> getWorks(WorkStatus status, WorkType type, Long flatmateId) {
        return workRepository.search(status, type, flatmateId)
                .stream()
                .map(WorkMapper::toResponse)
                .toList();
    }

    @Transactional
    public String updateWork(Long id, WorkRequest request) {
        Work work = findWork(id);
        WorkMapper.updateEntity(work, request);
        workRepository.save(work);
        return "Work Updated";
    }

    @Transactional
    public void deleteWork(Long id) {
        workRepository.delete(findWork(id));
    }

    @Transactional
    public WorkResponse assignWork(Long id, Long flatmateId) {
        Work work = findWork(id);
        if (work.getStatus() == WorkStatus.DONE) {
            throw new InvalidWorkOperationException("Cannot assign a work that is already DONE");
        }
        Flatmate flatmate = flatmateRepository.findById(flatmateId)
                .orElseThrow(() -> new FlatmateNotFoundException("Flatmate not found with ID: " + flatmateId));
        work.setAssignedTo(flatmate);
        return WorkMapper.toResponse(workRepository.save(work));
    }

    @Transactional
    public WorkResponse completeWork(Long id) {
        Work work = findWork(id);
        if (work.getStatus() == WorkStatus.DONE) {
            throw new InvalidWorkOperationException("Work is already completed");
        }
        work.setStatus(WorkStatus.DONE);
        work.setCompletedAt(LocalDateTime.now());
        return WorkMapper.toResponse(workRepository.save(work));
    }

    private Work findWork(Long id) {
        return workRepository.findById(id)
                .orElseThrow(() -> new WorkNotFoundException("Work not found with ID: " + id));
    }
}