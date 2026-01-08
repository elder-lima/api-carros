package com.api.carros.entities.dtos;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequestDTO(

    @NotBlank(message = "Username é obrigatório")
    String username,

    @NotBlank(message = "Password é obrigatória")
    String password

) {}
