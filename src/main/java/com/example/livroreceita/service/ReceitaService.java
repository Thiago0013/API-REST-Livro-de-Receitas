package com.example.livroreceita.service;

import com.example.livroreceita.dto.ReceitaDTO;
import com.example.livroreceita.exception.ReceitaDuplicadaException;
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
        if(repository.existsByTitulo(dto.titulo())){
            throw new ReceitaDuplicadaException("Já existe uma receita com esse nome!");
        }
        Receita receita = new Receita(dto);
        return repository.save(receita);
    }

    public List<Receita> listar(){
        return repository.findAll();
    }

    public List<Receita> buscar(String titulo){
        return repository.findByTituloContainingIgnoreCase(titulo);
    }

    public Receita modificar(Long id, ReceitaDTO dto){
        Receita receita = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não encontrado!"));

        receita.setTitulo(dto.titulo());
        receita.setDificuldade(dto.dificuldade());
        receita.setIngredientes(dto.ingredientes());
        receita.setModoPreparo((dto.modoPreparo()));

        return repository.save(receita);
    }
}
