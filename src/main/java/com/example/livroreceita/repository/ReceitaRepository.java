package com.example.livroreceita.repository;

import com.example.livroreceita.model.Receita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReceitaRepository extends JpaRepository<Receita, Long> {

    List<Receita> findByTituloContainingIgnoreCase(String titulo);

    boolean existsByTitulo(String titulo);
}
