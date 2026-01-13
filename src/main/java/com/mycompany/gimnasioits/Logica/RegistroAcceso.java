
package com.mycompany.gimnasioits.Logica;

import java.time.LocalDateTime;

public class RegistroAcceso {
    
    private LocalDateTime entrada;
    private LocalDateTime salida;

    public RegistroAcceso() {
    }

    public RegistroAcceso(LocalDateTime entrada, LocalDateTime salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public void setEntrada(LocalDateTime entrada) {
        this.entrada = entrada;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public void setSalida(LocalDateTime salida) {
        this.salida = salida;
    }
    
    @Override
    public String toString() {
        return "Entrada: " + entrada + " - Salida: " + (salida != null ? salida : "EN CURSO");
    }
    
}
