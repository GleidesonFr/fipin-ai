package com.fipin.fipin_backend.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fipin.fipin_backend.data.SigaaScrapingLogsDTO;
import com.fipin.fipin_backend.models.SigaaScrapingLogsModel;
import com.fipin.fipin_backend.repositories.SigaaScrapingLogsRepository;

@Service
public class SigaaScrapingLogsService {
    
    @Autowired
    private SigaaScrapingLogsRepository sigaaScrapingLogsRepository;

    public void registerScrapingLog(SigaaScrapingLogsDTO sigaaScrapingLogsDTO){
        SigaaScrapingLogsModel sigaaScrapingLogsModel = new SigaaScrapingLogsModel();
        sigaaScrapingLogsModel.setDateScraping(sigaaScrapingLogsDTO.dateScraping());
        sigaaScrapingLogsModel.setUser(sigaaScrapingLogsDTO.usersModel());
    }

    public List<SigaaScrapingLogsModel> findAllLogsByUser(UUID userId){
        return sigaaScrapingLogsRepository.findByUserId(userId);
    }

    public SigaaScrapingLogsModel findById(UUID id){
        return sigaaScrapingLogsRepository.findById(id).get();
    }

    public SigaaScrapingLogsModel createSigaaScrapingLog(SigaaScrapingLogsDTO sigaaScrapingLogsDTO) {
        SigaaScrapingLogsModel sigaaScrapingLog = new SigaaScrapingLogsModel();
        sigaaScrapingLog.setDateScraping(sigaaScrapingLogsDTO.dateScraping());
        sigaaScrapingLog.setStatus(sigaaScrapingLogsDTO.status());
        sigaaScrapingLog.setUser(sigaaScrapingLogsDTO.usersModel());
        return sigaaScrapingLogsRepository.save(sigaaScrapingLog);
    }
}
