package com.sistema.evento.service;

import com.sistema.evento.entidades.Atividade;
import com.sistema.evento.repository.AtividadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AtividadeService {

    private final AtividadeRepository atividadeRepository;

    public AtividadeService(AtividadeRepository atividadeRepository) {
        this.atividadeRepository = atividadeRepository;
    }

    public Atividade cadastrarAtividade(Atividade atividade){
        return atividadeRepository.save(atividade);
    }

    public Atividade buscarAtividadePorId(Integer id){
        Optional<Atividade> atividade = atividadeRepository.findById(id);
        return atividade.orElse(null);
    }

    public List<Atividade> listarAtividades(){
        return atividadeRepository.findAll();
    }

    public Atividade atualizarAtividade(Atividade atividade){
        Atividade atividadeAtualizada = atividadeRepository.findById(atividade.getId()).orElse(null);

        if(atividadeAtualizada ==  null){
            return null;
        }

        atividadeAtualizada.setNome(atividade.getNome());
        atividadeAtualizada.setDescricao(atividade.getDescricao());
        atividadeAtualizada.setPreco(atividade.getPreco());

        return atividadeRepository.save(atividadeAtualizada);
    }

    public boolean deletarAtividadePorId(Integer id){
        Optional<Atividade> atividade = atividadeRepository.findById(id);
        if(atividade.isPresent()){
            atividadeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
