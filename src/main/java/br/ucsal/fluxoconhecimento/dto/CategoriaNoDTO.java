package br.ucsal.fluxoconhecimento.dto;

import java.util.List;

public record CategoriaNoDTO(Long id, String nome, Long idPai, int nivel, String caminho, List<CategoriaNoDTO> filhos) {
}
