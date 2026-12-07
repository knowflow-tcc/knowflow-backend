package br.ucsal.fluxoconhecimento.dto;

import java.time.LocalDate;

import br.ucsal.fluxoconhecimento.model.StatusProblema;

public record FiltroBuscaDTO(
        String texto,
        Long categoriaId,
        Long departamentoId,
        StatusProblema status,
        LocalDate de,
        LocalDate ate,
        String ordem,
        boolean somenteFavoritos) {
}
