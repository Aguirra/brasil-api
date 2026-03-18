package br.com.brapi.cep.domain.valueobject;

import br.com.brapi.cep.domain.exception.CepInvalidoException;

import java.util.Objects;

public class Cep {

    private final String valor;

    public Cep (String valor) {
        if (valor == null || valor.isEmpty()) {
            throw new CepInvalidoException(valor, "O CEP não pode ser nulo ou vazio.");
        }
        if (!valor.matches("\\d{5}-?\\d{3}")) {
            throw new CepInvalidoException(valor, "O CEP deve estar no formato 12345678 ou 12345-678.");
        }

        String cepLimpo = valor.replaceAll("-", "");

        this.valor = cepLimpo;
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cep cep = (Cep) o;
        return Objects.equals(valor, cep.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(valor);
    }

    @Override
    public String toString() {
        return "Cep{" +
                "valor='" + valor + '\'' +
                '}';
    }
}
