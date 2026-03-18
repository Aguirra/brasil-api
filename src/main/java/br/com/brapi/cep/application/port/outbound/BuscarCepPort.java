package br.com.brapi.cep.application.port.outbound;

import br.com.brapi.cep.domain.model.Endereco;
import br.com.brapi.cep.domain.valueobject.Cep;

public interface BuscarCepPort {

    Endereco buscarPorCep(Cep cep);
}
