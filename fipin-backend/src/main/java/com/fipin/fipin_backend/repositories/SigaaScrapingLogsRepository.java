package com.fipin.fipin_backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fipin.fipin_backend.models.SigaaScrapingLogsModel;

@Repository
public interface SigaaScrapingLogsRepository extends JpaRepository<SigaaScrapingLogsModel, UUID> {
    List<SigaaScrapingLogsModel> findByUserId(UUID userId);
}
