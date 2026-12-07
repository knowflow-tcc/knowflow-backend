package br.ucsal.fluxoconhecimento.dto;

import br.ucsal.fluxoconhecimento.model.StatusProblema;
import jakarta.validation.constraints.NotNull;

public record StatusFormDTO(@NotNull(message = "Informe a situação: ABERTO ou RESOLVIDO.") StatusProblema status) {
}
