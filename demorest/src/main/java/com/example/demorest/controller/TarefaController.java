package com.example.demorest.controller;

import com.example.demorest.model.Tarefa;
import com.example.demorest.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tarefas") // Mapeia todos os métodos para o caminho /tarefas
public class TarefaController {

    @Autowired // Injeção de dependência do Repositório
    private TarefaRepository tarefaRepository;

    // 1. Criar uma tarefa (POST)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    // 2. Consultar todas as tarefas (GET)
    @GetMapping
    public List<Tarefa> consultarTodas() {
        return tarefaRepository.findAll();
    }

    // 3. Consultar uma tarefa específica pelo ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> consultarPorId(@PathVariable Long id) {
        return tarefaRepository.findById(id)
                .map(ResponseEntity::ok) // Se encontrar, retorna 200 OK
                .orElse(ResponseEntity.notFound().build()); // Se não, retorna 404 Not Found
    }

    // 4. Atualizar uma tarefa existente (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa detalhes) {
        return tarefaRepository.findById(id)
                .map(tarefaExistente -> {
                    tarefaExistente.setNome(detalhes.getNome());
                    tarefaExistente.setDataEntrega(detalhes.getDataEntrega());
                    tarefaExistente.setResponsavel(detalhes.getResponsavel());
                    
                    Tarefa tarefaAtualizada = tarefaRepository.save(tarefaExistente);
                    return ResponseEntity.ok(tarefaAtualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Remover uma tarefa (DELETE)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerTarefa(@PathVariable Long id) {
        tarefaRepository.deleteById(id);
    }
}