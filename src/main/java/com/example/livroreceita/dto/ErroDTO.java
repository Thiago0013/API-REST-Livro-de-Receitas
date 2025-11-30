package com.example.livroreceita.dto;

import java.time.LocalDateTime;

public record ErroDTO(
        String error,
        int codigoStatus,
        LocalDateTime time
) {}