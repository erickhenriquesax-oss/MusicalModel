package com.fag.musicalmodel.adapters.inbound.dto.simulador;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SimuladorRequestDTO(
        @NotNull(message = "O volume master é obrigatório")
        @Min(value = 0, message = "O volume deve estar entre 0 e 100")
        @Max(value = 100, message = "O volume deve estar entre 0 e 100")
        Integer volumeMaster
) {
}
