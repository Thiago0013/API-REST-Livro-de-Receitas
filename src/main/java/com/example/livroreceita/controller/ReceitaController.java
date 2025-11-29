package com.example.livroreceita.controller;

import com.example.livroreceita.dto.ReceitaDTO;
import com.example.livroreceita.model.Receita;
import com.example.livroreceita.service.ReceitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/receita")
public class ReceitaController {
    @Autowired
    private ReceitaService service;

    @PostMapping
    public Receita registrar(@RequestBody ReceitaDTO dto){
        return service.criar(dto);
    }

    @GetMapping
    public List<Receita> listar(){
        return service.listar();
    }
}
