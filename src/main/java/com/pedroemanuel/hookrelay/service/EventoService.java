package com.pedroemanuel.hookrelay.service;

import com.pedroemanuel.hookrelay.dto.EventoResposta;
import com.pedroemanuel.hookrelay.dto.NovoEvento;
import com.pedroemanuel.hookrelay.model.Evento;
import com.pedroemanuel.hookrelay.repository.EventoRepository;
import org.springframework.stereotype.Service;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public EventoResposta registrarEvento(NovoEvento dadosEvento){
        Evento evento = eventoRepository.save(new Evento(dadosEvento.tipo(), dadosEvento.payload()));
        return new EventoResposta(evento.getId(), evento.getStatus());
    }
}
