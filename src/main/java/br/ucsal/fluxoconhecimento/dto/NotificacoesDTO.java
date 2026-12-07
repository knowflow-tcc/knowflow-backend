package br.ucsal.fluxoconhecimento.dto;

import java.util.List;

public record NotificacoesDTO(long naoLidas, List<NotificacaoDTO> itens) {
}
