package com.padMatch.PadMatch.dto.response;

import java.time.LocalDate;
import java.util.List;

public record WeeklyReportResponse(LocalDate weekStart, LocalDate weekEnd,
                                   List<WeeklyReportRow> rows, int unassignedWorks) {}