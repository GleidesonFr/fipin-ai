package com.fipin.fipin_backend.data;

import java.util.UUID;

public record LoginResponseDTO(String token, String name, String email, UUID id) {
}
