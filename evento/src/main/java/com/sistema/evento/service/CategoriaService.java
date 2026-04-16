package com.sistema.evento.service;

import com.sistema.evento.entidades.Categoria;
import com.sistema.evento.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria cadastrarCategoria(Categoria categoria){
        return categoriaRepository.save(categoria);
    }

    public Categoria buscarCategoriaPorId(Integer id){
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        return categoria.orElse(null);
    }

    public List<Categoria> listarCategorias(){
        return categoriaRepository.findAll();
    }

    public Categoria atualizarCategoria(Categoria categoria){
        Categoria categoriaAtualizada = categoriaRepository.findById(categoria.getId()).orElse(null);
        if(categoriaAtualizada == null){
            return null;
        }

        categoriaAtualizada.setDescricao(categoria.getDescricao());

        return categoriaRepository.save(categoriaAtualizada);
    }

    public boolean deletarCategoriaPorId(@PathVariable Integer id){
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        if(categoria.isPresent()){
            categoriaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
