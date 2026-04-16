package com.sistema.evento.service;

import com.sistema.evento.entidades.Participante;
import com.sistema.evento.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;

    public ParticipanteService(ParticipanteRepository participanteRepository) {
        this.participanteRepository = participanteRepository;
    }

    public Participante cadastrarParticipante(Participante participante){
        return participanteRepository.save(participante);
    }

    public Participante buscarParticipantePorId(Integer id){
        Optional<Participante> participante = participanteRepository.findById(id);
        return participante.orElse(null);
    }

    public List<Participante> listarParticipantes() {
        return participanteRepository.findAll();
    }

    public Participante atualizarParticipante(Participante participante){
        Participante participanteAtualizado = participanteRepository.findById(participante.getId()).orElse(null);

        if(participanteAtualizado == null){
            return null;
        }

        participanteAtualizado.setNome(participante.getNome());
        participanteAtualizado.setEmail(participante.getEmail());

        return participanteRepository.save(participanteAtualizado);
    }

    public boolean deletarParticipantePorId(Integer id){
        Optional<Participante> participante = participanteRepository.findById(id);
        if(participante.isPresent()){
            participanteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
