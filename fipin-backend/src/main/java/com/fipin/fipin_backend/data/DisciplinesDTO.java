package com.fipin.fipin_backend.data;

import java.time.Instant;
import java.util.UUID;

import com.fipin.fipin_backend.models.CoursesModel;

import jakarta.validation.constraints.NotEmpty;

public record DisciplinesDTO(@NotEmpty UUID id, @NotEmpty String name, @NotEmpty String code, @NotEmpty Instant created_at, @NotEmpty Instant updated_at, @NotEmpty CoursesModel course) {
    
}
