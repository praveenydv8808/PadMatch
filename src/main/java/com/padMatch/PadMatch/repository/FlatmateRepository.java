package com.padMatch.PadMatch.repository;

import com.padMatch.PadMatch.entity.Flatmate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FlatmateRepository extends JpaRepository<Flatmate, Long> {
    Optional<Flatmate> findByEmail(String email);
    boolean existsByEmail(String email);
}