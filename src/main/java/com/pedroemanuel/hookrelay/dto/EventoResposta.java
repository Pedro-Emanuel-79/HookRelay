package com.pedroemanuel.hookrelay.dto;

import com.pedroemanuel.hookrelay.model.StatusEvento;

public record EventoResposta(Long id, StatusEvento statusEvento) {
}
