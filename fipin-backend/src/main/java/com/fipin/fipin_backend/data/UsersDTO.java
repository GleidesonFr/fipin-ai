package com.fipin.fipin_backend.data;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.fipin.fipin_backend.models.CoursesModel;
import com.fipin.fipin_backend.models.EventsModel;
import com.fipin.fipin_backend.models.GradesModel;
import com.fipin.fipin_backend.models.SigaaScrapingLogsModel;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public record UsersDTO(@NotEmpty UUID id, @NotEmpty String name, @NotEmpty String email, @NotEmpty @Min(value = 8) String hashPassword, CoursesModel courses, @NotEmpty int semester, @NotEmpty Instant created_at, @NotEmpty Instant updated_at, List<GradesModel> grades, List<EventsModel> events, List<SigaaScrapingLogsModel> sigaaScrapingLogs) {
}