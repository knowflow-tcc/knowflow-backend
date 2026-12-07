package br.ucsal.fluxoconhecimento.dto;

import java.time.LocalDateTime;

public record NotificacaoDTO(
        Long id,
        String mensagem,
        boolean lida,
        LocalDateTime dataHora,
        Long idProblema) {
}
