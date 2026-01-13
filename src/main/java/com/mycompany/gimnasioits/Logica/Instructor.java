
package com.mycompany.gimnasioits.Logica;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="instructores")
public class Instructor extends  Profesor{

    private int cantidadDisciplinas; // si es 5 o mas -> bono 10% del sueldo base 

    public Instructor() {
    }
    
    public Instructor(String cedula, String nombre) {
        super(cedula, nombre);
    }

    public int getCantidadDisciplinas() {
        return cantidadDisciplinas;
    }

    public void setCantidadDisciplinas(int cantidadDisciplinas) {
        this.cantidadDisciplinas = cantidadDisciplinas;
    }
    
    // Metodo para calcular sueldo
    @Override
    public double calcularSueldo() {
        double sueldoProg = getSueldoProporcional();
        
        //bono por 5 o mas disciplinas
        if (this.cantidadDisciplinas >= 5) {
            sueldoProg += (sueldoProg * 0.10);
        }
        
        return sueldoProg;
    }
    
    
    
}
