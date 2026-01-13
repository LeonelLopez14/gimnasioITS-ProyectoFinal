
package com.mycompany.gimnasioits.Logica;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.FetchType;
import javax.persistence.Transient;

@Entity
@Table(name="clases")
public class Clase implements Serializable {
    
    @Id
    private String id;
    
    private String nombre;      
    
    @ManyToOne
    private Instructor instructor; 
    
    private LocalTime hora;
    private int cupoMaximo;
    
 
    @OneToMany(mappedBy = "clase", fetch = FetchType.EAGER)
    private List<Inscripcion> inscripciones = new ArrayList<>();
    
    @Transient 
    private int inscritosActuales;
    
    public Clase() {
    }

    public Clase(String id, String nombre, Instructor instructor, LocalTime hora, int cupoMaximo) {
        this.id = id;
        this.nombre = nombre;
        this.instructor = instructor;
        this.hora = hora;
        this.cupoMaximo = cupoMaximo;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    public List<Inscripcion> getInscritos() {
        return inscripciones;
    }

    public int getInscritosActuales() {
        return inscritosActuales;
    }

    public void setInscritosActuales(int inscritosActuales) {
        this.inscritosActuales = inscritosActuales;
    }

    
    // checkea si hay cupos    
    public boolean hayCupo() {
     return inscripciones.size() < cupoMaximo;
}
    
    public List<Inscripcion> getInscripciones() {
            if (this.inscripciones == null) {
                this.inscripciones = new ArrayList<>();
    }
    return inscripciones;
}

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + hora + ") [" + inscritosActuales + "/" + cupoMaximo + "]";
    }
    
}
