package com.fipin.fipin_backend.data;

import java.time.Instant;
import java.util.UUID;

import com.fipin.fipin_backend.models.UsersModel;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public record GradesDTO(@NotEmpty UUID id, @NotEmpty @Min(value = 1) int semester, @NotEmpty Instant created_at, @NotEmpty Instant updated_at, @NotEmpty UsersModel usersModel, @NotEmpty double grade) {
}