package com.padMatch.PadMatch.dto.response;

public record WeeklyReportRow(Long flatmateId, String flatmateName,
                              int assigned, int completed, int onTime,
                              int pending, int overdue,
                              int completionRate, String rating) {}