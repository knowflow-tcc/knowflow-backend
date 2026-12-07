package br.ucsal.fluxoconhecimento.dto;

import jakarta.validation.constraints.NotBlank;

public record RecuperarSenhaDTO(
        @NotBlank(message = "Informe o seu e-mail.") String email) {
}
