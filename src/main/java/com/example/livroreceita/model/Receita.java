package com.example.livroreceita.model;

import com.example.livroreceita.dto.ReceitaDTO;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Receita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String dificuldade;

    @ElementCollection
    private List<String> ingredientes;

    private String modoPreparo;

    public Receita() {

    }

    public Receita(ReceitaDTO dto) {
        this.titulo = dto.titulo();
        this.dificuldade = dto.dificuldade();
        this.ingredientes = dto.ingredientes();
        this.modoPreparo = dto.modoPreparo();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<String> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<String> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }

    public void setModoPreparo(String modoPreparo) {
        this.modoPreparo = modoPreparo;
    }

    public String getModoPreparo() {
        return modoPreparo;
    }
}
