package com.padMatch.PadMatch.service;

import com.padMatch.PadMatch.dto.response.WeeklyReportResponse;
import com.padMatch.PadMatch.dto.response.WeeklyReportRow;
import com.padMatch.PadMatch.entity.Flatmate;
import com.padMatch.PadMatch.entity.Work;
import com.padMatch.PadMatch.entity.enums.WorkStatus;
import com.padMatch.PadMatch.repository.FlatmateRepository;
import com.padMatch.PadMatch.repository.WorkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final WorkRepository workRepository;
    private final FlatmateRepository flatmateRepository;

    public ReportService(WorkRepository workRepository, FlatmateRepository flatmateRepository) {
        this.workRepository = workRepository;
        this.flatmateRepository = flatmateRepository;
    }

    @Transactional(readOnly = true)
    public WeeklyReportResponse weeklyReport(LocalDate anyDateInWeek) {
        LocalDate today = LocalDate.now();
        LocalDate date = anyDateInWeek != null ? anyDateInWeek : today;
        LocalDate start = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate end = start.plusDays(6);
        // this is a dummy change
        List<Work> works = workRepository.findDueBetween(start, end);

        Map<Long, List<Work>> byFlatmate = works.stream()
                .filter(w -> w.getAssignedTo() != null)
                .collect(Collectors.groupingBy(w -> w.getAssignedTo().getId()));

        int unassigned = (int) works.stream().filter(w -> w.getAssignedTo() == null).count();

        List<WeeklyReportRow> rows = flatmateRepository.findAll().stream()
                .map(f -> buildRow(f, byFlatmate.getOrDefault(f.getId(), List.of()), today))
                .sorted(Comparator.comparingInt(r -> r.assigned() == 0 ? 101 : r.completionRate()))
                .toList();

        return new WeeklyReportResponse(start, end, rows, unassigned);
    }

    private WeeklyReportRow buildRow(Flatmate f, List<Work> works, LocalDate today) {
        int assigned = works.size();
        int completed = (int) works.stream().filter(w -> w.getStatus() == WorkStatus.DONE).count();
        int onTime = (int) works.stream()
                .filter(w -> w.getStatus() == WorkStatus.DONE && w.getCompletedAt() != null
                        && !w.getCompletedAt().toLocalDate().isAfter(w.getDueDate()))
                .count();
        int overdue = (int) works.stream()
                .filter(w -> w.getStatus() != WorkStatus.DONE && w.getDueDate().isBefore(today))
                .count();
        int rate = assigned == 0 ? 0 : completed * 100 / assigned;

        String rating;
        if (assigned == 0) rating = "NO_WORK";
        else if (rate >= 80) rating = "GOOD";
        else if (rate >= 50) rating = "AVERAGE";
        else rating = "POOR";

        return new WeeklyReportRow(f.getId(), f.getName(), assigned, completed, onTime,
                assigned - completed, overdue, rate, rating);
    }
}