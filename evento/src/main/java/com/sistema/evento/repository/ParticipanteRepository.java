package com.sistema.evento.repository;

import com.sistema.evento.entidades.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipanteRepository extends JpaRepository<Participante, Integer> {
}
