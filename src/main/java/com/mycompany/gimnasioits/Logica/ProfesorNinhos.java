
package com.mycompany.gimnasioits.Logica;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="profes_ninhos")
public class ProfesorNinhos extends Profesor {

    private String actividad; //gimnasia, basket, etc
    private String categoriaEdad; // preescolar, escolar, liceal

    public ProfesorNinhos() {
    }

    public ProfesorNinhos(String cedula, String nombre) {
        super(cedula, nombre);
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public String getCategoiriaEdad() {
        return categoriaEdad;
    }

    public void setCategoiriaEdad(String categoiriaEdad) {
        this.categoriaEdad = categoiriaEdad;
    }
     
@Override
    public double calcularSueldo() {
        return getSueldoProporcional();
}
}
