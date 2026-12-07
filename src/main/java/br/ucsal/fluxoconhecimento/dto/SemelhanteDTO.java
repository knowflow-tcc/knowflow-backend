package br.ucsal.fluxoconhecimento.dto;

import java.util.List;

public record SemelhanteDTO(
        Long id,
        String titulo,
        String status,
        String statusRotulo,
        String categoriaCaminho,
        int semelhanca,
        List<String> termosEmComum,
        String solucaoValidada) {
}
