package com.sistema.evento.controller;

import com.sistema.evento.entidades.Bloco;
import com.sistema.evento.service.BlocoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blocos")
public class BlocoController {

    private final BlocoService blocoService;

    public BlocoController(BlocoService blocoService) {
        this.blocoService = blocoService;
    }

    @PostMapping
    public Bloco cadastrarBloco(@RequestBody Bloco bloco) {
        return blocoService.cadastrarBloco(bloco);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bloco> buscarBlocoPorId(@PathVariable Integer id) {
        Bloco bloco = blocoService.buscarBlocoPorId(id);
        if (bloco == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(bloco);
    }

    @GetMapping
    public List<Bloco> listarBloco() {
        return blocoService.listarBlocos();
    }

    @PutMapping
    public ResponseEntity<Bloco> atualizarBloco(@RequestBody Bloco bloco) {
        Bloco blocoAtualizado = blocoService.atualizarBloco(bloco);
        if (blocoAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(blocoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarBlocoPorId(@PathVariable Integer id) {
        if(blocoService.deletarBlocoPorId(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
