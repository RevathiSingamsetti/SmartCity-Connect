
package com.smartcity.controller;

import com.smartcity.entity.Issue;
import com.smartcity.repository.IssueRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "*")
public class IssueController {

    private final IssueRepository issueRepository;

    public IssueController(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    // Submit a new complaint
    @PostMapping
    public Issue createIssue(@RequestBody Issue issue) {
        return issueRepository.save(issue);
    }

    // Get all complaints
    @GetMapping
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    // Get complaint by ID
    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable Long id) {
        return issueRepository.findById(id).orElse(null);
    }

    // Update complaint status
    @PutMapping("/{id}/status")
    public Issue updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Issue issue = issueRepository.findById(id).orElse(null);

        if (issue != null) {
            issue.setStatus(status);
            return issueRepository.save(issue);
        }

        return null;
    }

    // Delete complaint
    @DeleteMapping("/{id}")
    public String deleteIssue(@PathVariable Long id) {

        if (issueRepository.existsById(id)) {
            issueRepository.deleteById(id);
            return "Issue deleted successfully";
        }

        return "Issue not found";
    }
}
