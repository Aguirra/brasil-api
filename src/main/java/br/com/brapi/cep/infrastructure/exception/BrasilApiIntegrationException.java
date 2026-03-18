package br.com.brapi.cep.infrastructure.exception;

public class BrasilApiIntegrationException extends RuntimeException{

    public BrasilApiIntegrationException(String message) {
        super(message);
    }

    public BrasilApiIntegrationException(String message, Throwable cause) {
        super(message, cause);
    }
}
