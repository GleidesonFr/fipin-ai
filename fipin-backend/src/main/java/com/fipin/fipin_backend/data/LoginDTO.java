package com.fipin.fipin_backend.data;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public record LoginDTO(@NotEmpty String email, @NotEmpty @Min(value = 8) String password) {
    
}
