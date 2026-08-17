package com.anirudh.guesstheword.controller;

import com.anirudh.guesstheword.dto.DailyReportResponse;
import com.anirudh.guesstheword.dto.UserReportResponse;
import com.anirudh.guesstheword.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final ReportService reportService;

    public AdminController(
            ReportService reportService) {

        this.reportService = reportService;
    }

    @GetMapping("/report/daily")
    public DailyReportResponse dailyReport(
            @RequestParam String date) {

        LocalDate localDate =
                LocalDate.parse(date);

        return reportService.getDailyReport(
                localDate
        );
    }

    @GetMapping("/report/user/{username}")
    public List<UserReportResponse> userReport(
            @PathVariable String username) {

        return reportService.getUserReport(
                username
        );
    }
}