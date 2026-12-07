package br.ucsal.fluxoconhecimento.dto;

import java.time.LocalDateTime;

public record AnexoDTO(
        Long id,
        String nomeArquivo,
        String tipoConteudo,
        long tamanho,
        boolean imagem,
        LocalDateTime dataHora,
        String autorNome,
        boolean podeArquivar) {
}
