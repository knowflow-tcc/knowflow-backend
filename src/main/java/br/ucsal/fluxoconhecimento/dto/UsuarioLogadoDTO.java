package br.ucsal.fluxoconhecimento.dto;

public record UsuarioLogadoDTO(
        Long id,
        String nome,
        String email,
        String perfil,
        String perfilRotulo,
        Long departamentoId,
        String departamentoNome) {
}
