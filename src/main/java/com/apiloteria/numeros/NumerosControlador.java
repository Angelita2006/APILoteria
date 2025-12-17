package com.apiloteria.numeros;

import com.apiloteria.Servicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class NumerosControlador {

    private final Servicio servicio;

    public NumerosControlador(Servicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/numeros")
    public List<Numero> listarNumerosDisponibles() {
        return servicio.listarNumerosDisponibles();
    }

    @GetMapping("/numeros/{digitos}")
    public ResponseEntity<Numero> obtenerNumero(@PathVariable String digitos) {
        Numero numero = servicio.obtenerNumero(digitos);
        if (numero == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } else {
            return ResponseEntity.ok(numero);
        }
    }

    @PatchMapping("/numeros/{digitos}")
    public ResponseEntity<String> comprarDecimos(@PathVariable String digitos, @RequestBody Integer cantidad) {
        Numero numero = servicio.obtenerNumero(digitos);
        if (numero == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El número %s no existe.".formatted(digitos));
        } else if (numero.getCantidad()<cantidad) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El número no tiene %d décimos disponibles, décimos disponibles actualmente: %d.".formatted(cantidad, numero.getCantidad()));
        } else {
            numero.setCantidad(numero.getCantidad() - cantidad);
            servicio.actualizarNumero(numero);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

}
