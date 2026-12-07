package br.ucsal.fluxoconhecimento.excecao;

public class FalhaAutenticacaoException extends RuntimeException {

    public FalhaAutenticacaoException(String mensagem) {
        super(mensagem);
    }
}
