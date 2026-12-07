package br.ucsal.fluxoconhecimento.dto;

import java.util.List;

public record CategoriaDTO(Long id, String nome, Long idPai, int nivel, String caminho, List<String> caminhoPartes) {
}
