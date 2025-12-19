package com.example.virtualthreads.controller;

import com.example.virtualthreads.models.CombinedResult;
import com.example.virtualthreads.service.ExternalDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VirtualThreadsController {

    private final ExternalDataService service;

    public VirtualThreadsController(ExternalDataService service) {
        this.service = service;
    }

    @GetMapping("/users/{id}/data")
    public CombinedResult getUserData(@PathVariable int id) {
        return service.fetchUserData(id);
    }
}
