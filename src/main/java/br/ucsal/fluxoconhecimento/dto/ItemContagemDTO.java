package br.ucsal.fluxoconhecimento.dto;

public record ItemContagemDTO(String rotulo, long quantidade, Long id) {

    public ItemContagemDTO(String rotulo, long quantidade) {
        this(rotulo, quantidade, null);
    }
}
