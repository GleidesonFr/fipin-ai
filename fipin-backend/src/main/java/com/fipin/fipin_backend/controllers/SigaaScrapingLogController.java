package com.fipin.fipin_backend.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.data.SigaaScrapingLogsDTO;
import com.fipin.fipin_backend.models.SigaaScrapingLogsModel;
import com.fipin.fipin_backend.services.SigaaScrapingLogsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/scraping-logs")
public class SigaaScrapingLogController {
    
    @Autowired
    private SigaaScrapingLogsService scrapingLogsService;

    @PostMapping("/")
    public ResponseEntity<SigaaScrapingLogsModel> createSigaaScrapingLog(@RequestBody SigaaScrapingLogsDTO sigaaScrapingLogsDTO) {
        SigaaScrapingLogsModel sigaaScrapingLog = scrapingLogsService.createSigaaScrapingLog(sigaaScrapingLogsDTO);
        return new ResponseEntity<>(sigaaScrapingLog, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SigaaScrapingLogsModel>> listScrapingLogsByUser(@PathVariable UUID userId) {
        List<SigaaScrapingLogsModel> scrapingLogs = scrapingLogsService.findAllLogsByUser(userId);
        return new ResponseEntity<>(scrapingLogs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SigaaScrapingLogsModel> getScrapingLogById(@PathVariable UUID id) {
        SigaaScrapingLogsModel scrapingLog = scrapingLogsService.findById(id);
        return new ResponseEntity<>(scrapingLog, HttpStatus.OK);   
    }
    
}
