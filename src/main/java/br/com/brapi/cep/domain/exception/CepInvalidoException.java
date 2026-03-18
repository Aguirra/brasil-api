package br.com.brapi.cep.domain.exception;

public class CepInvalidoException extends RuntimeException {

    private final String valor;
    public CepInvalidoException(String valor, String message) {
        super(message);
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
