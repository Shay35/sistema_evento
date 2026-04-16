package com.sistema.evento.controller;

import com.sistema.evento.entidades.Participante;
import com.sistema.evento.service.ParticipanteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/participantes")
public class ParticipanteController {

    private final ParticipanteService participanteService;

    public ParticipanteController(ParticipanteService participanteService) {
        this.participanteService = participanteService;
    }

    @PostMapping
    public Participante cadastrarParticipante(@RequestBody Participante participante){
        return participanteService.cadastrarParticipante(participante);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Participante> buscarParticipantePorId(@PathVariable Integer id){
        Participante participante = participanteService.buscarParticipantePorId(id);
        if(participante == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(participante);
    }

    @GetMapping
    public List<Participante> listarParticipantes(){
        return participanteService.listarParticipantes();
    }

    @PutMapping
    public ResponseEntity<Participante> atualizarParticipante(@RequestBody Participante participante){
        Participante participanteAtualizado = participanteService.atualizarParticipante(participante);
        if(participanteAtualizado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(participanteAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarParticipantePorId(@PathVariable Integer id){
        if (participanteService.deletarParticipantePorId(id))  {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
