
package com.mycompany.gimnasioits.Logica;

import java.time.LocalDate;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="socios")
public class Socio {
    
    @Id
    private String cedula;
    
    private String nombre;
    private String direccion;
    private String telefono;
    private String email;
    
    @Enumerated(EnumType.STRING)
    private TipoDeSocio tipo;
    
    
    private LocalDate inicioMensualidad;
    private String contactoEmergencia;
    private String infoMedica;
    
    @OneToOne (cascade = CascadeType.ALL)
    private ReferenteAdulto referente;

    @OneToMany(mappedBy = "socio")
    private List<Inscripcion> inscripciones;
    
    public Socio() {
    }

    public Socio(String cedula, String nombre, TipoDeSocio tipo, LocalDate inicioMensualidad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.tipo = tipo;
        this.inicioMensualidad = inicioMensualidad;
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

    public TipoDeSocio getTipo() {
        return tipo;
    }

    public void setTipo(TipoDeSocio tipo) {
        this.tipo = tipo;
    }

    public LocalDate getInicioMensualidad() {
        return inicioMensualidad;
    }

    public void setInicioMensualidad(LocalDate inicioMensualidad) {
        this.inicioMensualidad = inicioMensualidad;
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }

    public String getInfoMedica() {
        return infoMedica;
    }

    public void setInfoMedica(String infoMedica) {
        this.infoMedica = infoMedica;
    }

    public ReferenteAdulto getReferente() {
        return referente;
    }

    public void setReferente(ReferenteAdulto referente) {
        this.referente = referente;
    }
    
    @Override
    public String toString() {
        return nombre + " (" + cedula + ")";
    }
    
}
