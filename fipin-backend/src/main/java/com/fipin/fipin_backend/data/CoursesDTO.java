package com.fipin.fipin_backend.data;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.fipin.fipin_backend.models.DisciplinesModel;

import jakarta.validation.constraints.NotEmpty;

public record CoursesDTO(@NotEmpty UUID id, @NotEmpty String name, @NotEmpty String acronym, @NotEmpty Instant created_at, @NotEmpty Instant updated_at, List<DisciplinesModel> disciplines) {
}
