package com.pedroemanuel.hookrelay.controller;

import com.pedroemanuel.hookrelay.dto.EventoResposta;
import com.pedroemanuel.hookrelay.dto.NovoEvento;
import com.pedroemanuel.hookrelay.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public EventoResposta receber(@Valid @RequestBody NovoEvento dados) {
        return service.registrarEvento(dados);
    }
}