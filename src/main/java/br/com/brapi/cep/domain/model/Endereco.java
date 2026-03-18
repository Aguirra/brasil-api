package br.com.brapi.cep.domain.model;

import br.com.brapi.cep.domain.exception.EnderecoInvalidoException;
import br.com.brapi.cep.domain.valueobject.Cep;

import java.util.Objects;

public class Endereco {

    private final Cep cep;
    private final String state;
    private final String city;
    private final String neighborhood;
    private final String street;

    public Endereco (Cep cep, String state, String city, String neighborhood, String street) {

        if ( cep == null ) {
            throw new EnderecoInvalidoException("Cep é Obrigatorio para criar um Endereco");
        }

        this.cep = cep;
        this.state = state;
        this.city = city;
        this.neighborhood = neighborhood;
        this.street = street;
    }

    public Cep getCep() {
        return cep;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Endereco endereco = (Endereco) o;
        return Objects.equals(cep, endereco.cep) && Objects.equals(state, endereco.state) && Objects.equals(city, endereco.city) && Objects.equals(neighborhood, endereco.neighborhood) && Objects.equals(street, endereco.street);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cep, state, city, neighborhood, street);
    }

    @Override
    public String toString() {
        return "Endereco{" +
                "cep=" + cep +
                ", state='" + state + '\'' +
                ", city='" + city + '\'' +
                ", neighborhood='" + neighborhood + '\'' +
                ", street='" + street + '\'' +
                '}';
    }

    public String getState() {
        return state;
    }

    public String getCity() {
        return city;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getStreet() {
        return street;
    }
}
