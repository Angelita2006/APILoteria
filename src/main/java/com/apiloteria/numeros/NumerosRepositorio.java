package com.apiloteria.numeros;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NumerosRepositorio extends ListCrudRepository<Numero, String> {

    Numero findByDigitos(String digitos);

}
