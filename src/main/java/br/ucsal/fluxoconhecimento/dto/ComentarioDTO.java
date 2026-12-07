package br.ucsal.fluxoconhecimento.dto;

import java.time.LocalDateTime;

public record ComentarioDTO(
        Long id,
        String texto,
        LocalDateTime dataHora,
        String autorNome,
        boolean podeArquivar) {
}
