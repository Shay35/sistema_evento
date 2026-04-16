package com.sistema.evento.controller;

import com.sistema.evento.entidades.Atividade;
import com.sistema.evento.service.AtividadeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/atividades")
public class AtividadeController {

    private final AtividadeService atividadeService;

    public AtividadeController(AtividadeService atividadeService) {
        this.atividadeService = atividadeService;
    }

    @PostMapping
    public Atividade cadastrarAtividade(@RequestBody Atividade atividade) {
        return atividadeService.cadastrarAtividade(atividade);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Atividade> buscarAtividadePorId(@PathVariable Integer id) {
        Atividade atividade = atividadeService.buscarAtividadePorId(id);
        if (atividade == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atividade);
    }

    @GetMapping
    public List<Atividade> listarAtividades() {
        return atividadeService.listarAtividades();
    }

    @PutMapping
    public ResponseEntity<Atividade> atualizarAtividade(@RequestBody Atividade atividade) {
        Atividade atividadeAtualizada = atividadeService.atualizarAtividade(atividade);
        if (atividadeAtualizada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atividadeAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAtividadePorId(@PathVariable Integer id) {
        if (atividadeService.deletarAtividadePorId(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
