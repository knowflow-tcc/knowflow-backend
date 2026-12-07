package br.ucsal.fluxoconhecimento.model;

public enum StatusProblema {
    ABERTO("Aberto"),
    RESOLVIDO("Resolvido");

    private final String rotulo;

    StatusProblema(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }
}
