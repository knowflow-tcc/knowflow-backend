package br.ucsal.fluxoconhecimento.model;

public enum AcaoHistorico {
    INCLUSAO("Inclusão"),
    ALTERACAO("Alteração"),
    ARQUIVAMENTO("Arquivamento"),
    VALIDACAO("Validação"),
    DESATIVACAO("Desativação"),
    REATIVACAO("Reativação"),
    ANONIMIZACAO("Anonimização");

    private final String rotulo;

    AcaoHistorico(String rotulo) {
        this.rotulo = rotulo;
    }

    public String getRotulo() {
        return rotulo;
    }
}
