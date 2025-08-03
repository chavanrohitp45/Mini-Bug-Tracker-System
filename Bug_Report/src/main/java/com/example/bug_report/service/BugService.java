package com.example.bug_report.service;

import com.example.bug_report.model.*;
import com.example.bug_report.repository.BugRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BugService {
    @Autowired
    private BugRepository bugRepository;

    public Bug reportBug(Bug bug) {
        bug.setReportedAt(LocalDateTime.now());
        bug.setStatus(Status.OPEN);
        return bugRepository.save(bug);
    }

    public List<Bug> getAllBugs() {
        return bugRepository.findAll();
    }

    public Bug updateStatus(Long bugId, Status status) {
        Bug bug = bugRepository.findById(bugId)
            .orElseThrow(() -> new RuntimeException("Bug not found with ID: " + bugId));

        bug.setStatus(status);
        bug.setUpdatedAt(LocalDateTime.now());

        return bugRepository.save(bug);
    }

}