
package com.mycompany.gimnasioits.Logica;


import com.mycompany.gimnasioits.Logica.Clase; 
import com.mycompany.gimnasioits.Logica.Socio; 
import com.mycompany.gimnasioits.Logica.Inscripcion;
import com.mycompany.gimnasioits.persistencia.InscripcionDAO;
import com.mycompany.gimnasioits.persistencia.InscripcionDAOImplementado;
import java.time.LocalDate;
import java.util.List;

public class ServiciosInscripcion {

    private final InscripcionDAO dao = new InscripcionDAOImplementado();

    public void inscribir(Socio socio, Clase clase) {

       // validacion
       int existe = dao.contarInscripcionExistente(socio.getCedula(), clase.getId());
        
        if (existe > 0) {
            throw new IllegalStateException("El socio " + socio.getNombre() + 
                                                                " ya está inscripto en esta clase.");
        }
        int inscriptos = dao.contarPorClase(clase.getId());

        if (inscriptos >= clase.getCupoMaximo()) {
            throw new IllegalStateException("No hay cupos disponibles para esta clase.");
        }

        // inscripcion correcta si hay cupo
        Inscripcion i = new Inscripcion();
        i.setSocio(socio);
        i.setClase(clase);
        i.setFecha(LocalDate.now());

        dao.crear(i);
        
        if (clase.getInscripciones() != null) {
            clase.getInscripciones().add(i);
        }
    }
    public List<Inscripcion> listar() {
        return dao.listar();
    }

public List<Inscripcion> buscarPorClase(String idClase) {
    return dao.buscarPorClase(idClase);
    }

public int contarPorClase(String idClase) { 
    return dao.contarPorClase(idClase);
}
}

