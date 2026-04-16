package com.sistema.evento.service;

import com.sistema.evento.entidades.Bloco;
import com.sistema.evento.repository.BlocoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlocoService {

    private final BlocoRepository blocoRepository;

    public BlocoService(BlocoRepository blocoRepository) {
        this.blocoRepository = blocoRepository;
    }

    public Bloco cadastrarBloco(Bloco bloco){
        return blocoRepository.save(bloco);
    }

    public Bloco buscarBlocoPorId(Integer id){
        Optional<Bloco> bloco = blocoRepository.findById(id);
        return bloco.orElse(null);
    }

    public List<Bloco> listarBlocos() {
        return blocoRepository.findAll();
    }

    public Bloco atualizarBloco(Bloco bloco){
        Bloco blocoAtualizado = blocoRepository.findById(bloco.getId()).orElse(null);
        if(blocoAtualizado == null){
            return null;
        }

        blocoAtualizado.setInicio(bloco.getInicio());
        blocoAtualizado.setFim(bloco.getFim());

        return blocoRepository.save(blocoAtualizado);
    }

    public boolean deletarBlocoPorId(Integer id){
        Optional<Bloco> bloco = blocoRepository.findById(id);
        if(bloco.isPresent()){
            blocoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
