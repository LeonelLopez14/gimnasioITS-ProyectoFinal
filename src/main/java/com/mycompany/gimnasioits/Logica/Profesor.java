
package com.mycompany.gimnasioits.Logica;

import javax.persistence.Id;
import javax.persistence.*;
import java.io.Serializable;

@Entity 
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Profesor {
    
    @Id
    private String cedula;
    
    private String nombre;
    private String direccion;
    private String telefono;
    private String email;
    
    private String especialidad;
    private int horasTrabajo; // por semana
    private double sueldoBase; //  * 40hrs

    public Profesor() {
    }

    public Profesor(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getHorasTrabajo() {
        return horasTrabajo;
    }

    public void setHorasTrabajo(int horasTrabajo) {
        this.horasTrabajo = horasTrabajo;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public double getSueldoProporcional() {
        return (this.getSueldoBase() / 40.0) * this.getHorasTrabajo();
    }
    
    public abstract double calcularSueldo();
    
}
