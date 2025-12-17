package com.apiloteria;

import com.apiloteria.numeros.Numero;
import com.apiloteria.numeros.NumerosRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Servicio {

    private final NumerosRepositorio numerosRepositorio;

    public Servicio(NumerosRepositorio numerosRepositorio) {
        this.numerosRepositorio = numerosRepositorio;
    }

    public List<Numero> listarNumerosDisponibles() {
        return numerosRepositorio.findAll();
    }

    public Numero obtenerNumero(String digitos) {
        return numerosRepositorio.findByDigitos(digitos);
    }

    public void actualizarNumero(Numero numero) {
        numerosRepositorio.save(numero);
    }

}
