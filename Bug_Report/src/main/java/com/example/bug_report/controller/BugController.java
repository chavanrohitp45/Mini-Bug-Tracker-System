package com.example.bug_report.controller;

import com.example.bug_report.model.*;
import com.example.bug_report.service.BugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bugs")
public class BugController {
    @Autowired
    private BugService bugService;

    @PostMapping("/report")
    public Bug reportBug(@RequestBody Bug bug) {
        return bugService.reportBug(bug);
    }

    @GetMapping
    public List<Bug> getAllBugs() {
        return bugService.getAllBugs();
    }

    @PutMapping("/{id}/status")
    public Bug updateStatus(@PathVariable Long id, @RequestParam Status status) {
        return bugService.updateStatus(id, status);
    }
}
