package com.example.livroreceita.dto;

import java.util.List;

public record ReceitaDTO(
        String titulo,
        String dificuldade,
        List<String> ingredientes,
        String modoPreparo) {}
