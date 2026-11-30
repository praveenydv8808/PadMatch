package com.padMatch.PadMatch.service;

import com.padMatch.PadMatch.dto.request.FlatmateRequest;
import com.padMatch.PadMatch.dto.response.FlatmateResponse;
import com.padMatch.PadMatch.entity.Flatmate;
import com.padMatch.PadMatch.exception.FlatmateAlreadyExistException;
import com.padMatch.PadMatch.exception.FlatmateNotFoundException;
import com.padMatch.PadMatch.mapper.FlatmateMapper;
import com.padMatch.PadMatch.repository.FlatmateRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlatmateService {

    @Autowired
    private FlatmateRepository repository;

    public String addFlatmate(FlatmateRequest request) {
        Optional<Flatmate> dbFlatmate = repository.findByEmail(request.getEmail());
        if(!dbFlatmate.isPresent()) {
            Flatmate flatmate = FlatmateMapper.toEntity(request);
            repository.save(flatmate);
            return "Flatmate ID: "+flatmate.getId();
        }else {
            throw new FlatmateAlreadyExistException("Flatmate already exist with email: "+ request.getEmail());
        }
    }
    // this is a dummy change
    public String updateFlatmate(Long id, FlatmateRequest request) {
        Optional<Flatmate> dbFlatmate = repository.findById(id);
        if(dbFlatmate.isPresent()){
            Flatmate updatedRequest = FlatmateMapper.toEntity(request);
            updatedRequest.setId(id);
            repository.save(updatedRequest);
            return "Flatmate Updated";
        } else {
            throw new FlatmateNotFoundException("Flatmate not found with email : " + request.getEmail());
        }
    }

    @Transactional
    public void deleteFlatmate(Long id) {
        Flatmate flatmate = repository.findById(id)
                .orElseThrow(() -> new FlatmateNotFoundException("Flatmate not found with ID: " + id));
        flatmate.getWorks().forEach(w -> w.setAssignedTo(null));
        repository.delete(flatmate);
    }

    @Transactional
    public List<FlatmateResponse> getAllFlatmates() {
        return repository.findAll().stream().map(FlatmateMapper::toResponse).toList();
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public FlatmateResponse getFlatmateById(Long id) {
        Flatmate flatmate = repository.findById(id)
                .orElseThrow(() -> new FlatmateNotFoundException("Flatmate not found with ID: " + id));
        return FlatmateMapper.toResponse(flatmate);
    }
}
