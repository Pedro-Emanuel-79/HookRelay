package com.pedroemanuel.hookrelay.repository;

import com.pedroemanuel.hookrelay.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
