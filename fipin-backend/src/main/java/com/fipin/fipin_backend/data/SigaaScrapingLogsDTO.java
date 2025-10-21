package com.fipin.fipin_backend.data;

import java.time.Instant;
import java.util.UUID;

import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.models.Enums.Status;

import jakarta.validation.constraints.NotEmpty;

public record SigaaScrapingLogsDTO(@NotEmpty UUID id, @NotEmpty Instant dateScraping, @NotEmpty Status status, @NotEmpty UsersModel usersModel) {
    
}
