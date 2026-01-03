package com.api.carros.entities.dtos;

import com.api.carros.entities.enums.CarroStatus;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.Year;

public record CarroRequestDTO(

        @NotBlank(message = "Modelo é obrigatório")
        @Size(min = 2, max = 60)
        String modelo,

        @NotBlank(message = "Marca é obrigatório")
        @Size(min = 2, max = 60)
        String marca,

        @NotNull(message = "Ano é obrigatório")
        Integer ano,

        @Size(max = 30)
        String cor,

        @NotNull(message = "Quilometragem é obrigatório")
        @PositiveOrZero
        Integer quilometragem,

        @NotBlank(message = "Placa é obrigatório")
        @Pattern(regexp = "[A-Z]{3}[0-9][A-Z0-9][0-9]{2}",
        message = "Formato de placa inválido (AAA1A23)")
        String placa,

        @NotNull(message = "Preço é obrigatório")
        @Positive
        BigDecimal preco,

        @NotNull(message = "Status é obrigatório")
        CarroStatus carroStatus) {
}
