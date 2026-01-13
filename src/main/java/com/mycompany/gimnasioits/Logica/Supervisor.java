
package com.mycompany.gimnasioits.Logica;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="supervisores")
public class Supervisor extends Profesor {

    private String turno; //manhana o tarde
    private String areaSupervisada; //instructor, profeninhos o sala

    public Supervisor() {
    }

    public Supervisor(String cedula, String nombre) {
        super(cedula, nombre);
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getAreaSupervisada() {
        return areaSupervisada;
    }

    public void setAreaSupervisada(String areaSupervisada) {
        this.areaSupervisada = areaSupervisada;
    }

@Override
    public double calcularSueldo() {
        return getSueldoProporcional();
}

}
