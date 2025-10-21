package com.fipin.fipin_backend.data;

import java.time.Instant;
import java.util.UUID;

import com.fipin.fipin_backend.models.UsersModel;

import jakarta.validation.constraints.NotEmpty;

public record EventsDTO(@NotEmpty UUID id, @NotEmpty String title, @NotEmpty String description, @NotEmpty Instant date, UsersModel usersModel, @NotEmpty Instant created_at, @NotEmpty Instant updated_at) {
}
