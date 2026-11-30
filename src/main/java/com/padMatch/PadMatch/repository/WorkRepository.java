package com.padMatch.PadMatch.repository;

import com.padMatch.PadMatch.entity.Work;
import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.entity.enums.WorkType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface WorkRepository extends JpaRepository<Work, Long> {

    @Query("""
            SELECT w FROM Work w LEFT JOIN w.assignedTo a
            WHERE (:status IS NULL OR w.status = :status)
              AND (:type IS NULL OR w.type = :type)
              AND (:flatmateId IS NULL OR a.id = :flatmateId)
            """)
    List<Work> search(@Param("status") WorkStatus status,
                      @Param("type") WorkType type,
                      @Param("flatmateId") Long flatmateId);

    @Query("SELECT w FROM Work w LEFT JOIN FETCH w.assignedTo WHERE w.dueDate BETWEEN :start AND :end")
    List<Work> findDueBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);
}