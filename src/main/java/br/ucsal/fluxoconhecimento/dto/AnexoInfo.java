package br.ucsal.fluxoconhecimento.dto;

import java.time.LocalDateTime;

public record AnexoInfo(
        Long id,
        String nomeArquivo,
        String tipoConteudo,
        long tamanho,
        LocalDateTime dataHora,
        Long idAutor,
        String autorNome,
        Long idProblema,
        Long idSolucao) {
}
