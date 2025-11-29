package com.example.livroreceita.service;

import com.example.livroreceita.dto.ReceitaDTO;
import com.example.livroreceita.model.Receita;
import com.example.livroreceita.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceitaService {
    @Autowired
    private ReceitaRepository repository;

    public Receita criar(ReceitaDTO dto) {
        Receita receita = new Receita(dto);
        return repository.save(receita);
    }

    public List<Receita> listar(){
        return repository.findAll();
    }
}
