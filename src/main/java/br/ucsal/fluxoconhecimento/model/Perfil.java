package br.ucsal.fluxoconhecimento.model;

public enum Perfil {
    COLABORADOR("Colaborador"),
    GESTOR("Gestor"),
    ADMINISTRADOR("Administrador");

    private final String rotulo;

    Perfil(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }
}
