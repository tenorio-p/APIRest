package com.example.demorest.repository;

import com.example.demorest.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<Tipo da Entidade, Tipo da Chave Primária>
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Não precisa adicionar nenhum método aqui.
    // findAll(), findById(), save(), deleteById() já estão disponíveis.
}