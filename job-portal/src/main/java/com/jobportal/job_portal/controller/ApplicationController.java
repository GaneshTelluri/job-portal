package com.jobportal.job_portal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.job_portal.entity.Application;
import com.jobportal.job_portal.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;
    @PostMapping
    public Application apply(@RequestBody Application application) {
        return applicationService.applyForJob(application);
    }
    @GetMapping
    public List<Application> getAll() {
        return applicationService.getAllApplications();
    }
}
