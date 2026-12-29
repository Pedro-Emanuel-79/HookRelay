package com.pedroemanuel.hookrelay.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NovoEvento(
        @NotBlank @Size(max = 100) String tipo,
        @NotBlank String payload) {
}
