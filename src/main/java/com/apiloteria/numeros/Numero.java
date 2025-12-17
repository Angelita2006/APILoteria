package com.apiloteria.numeros;

import org.springframework.data.annotation.Id;

public class Numero {

    @Id
    private String digitos;
    private Integer cantidad;

    public Numero() {
        this.digitos = "";
        this.cantidad = 0;
    }

    public Numero(String digitos, Integer cantidad) {
        this.digitos = digitos;
        this.cantidad = cantidad;
    }

    public String getDigitos() {
        return digitos;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
