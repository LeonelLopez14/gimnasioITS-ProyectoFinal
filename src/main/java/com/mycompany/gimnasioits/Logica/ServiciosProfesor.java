
package com.mycompany.gimnasioits.Logica;

import com.mycompany.gimnasioits.persistencia.ProfesorDAO;
import com.mycompany.gimnasioits.persistencia.ProfesorDAOImplementado;
import com.mycompany.gimnasioits.Logica.Profesor;
import java.util.List;
import java.util.stream.Collectors;


public class ServiciosProfesor {
    
    private final ProfesorDAO dao = new ProfesorDAOImplementado(); 
    
    //CRUD
    
    public void crear(Profesor p) {
        validarProfesor(p);
        dao.crear(p);
    }
    
    public Profesor buscar(String cedula) {
        return dao.buscar(cedula);
    }
    
    public void actualizar(Profesor p ) {
        validarProfesor(p);
        dao.actualizar(p);
    }
    
    public void eliminar(Profesor p) {
        dao.eliminar(p);
    }
    
    public List<Profesor> listar() {
        return dao.listar();
    }
    
    //logica validar profesores
    private void validarProfesor(Profesor p) {
        if (p.getCedula() == null || p.getCedula().isEmpty())
            throw new IllegalArgumentException("La cedula es obligatoria");
        if (p.getNombre() == null || p.getNombre().isEmpty())
           throw new IllegalArgumentException("El nombre es obligatorio");
        if(p.getHorasTrabajo() <= 0)
             throw new IllegalArgumentException("Horas de trabajo invalidas");
    }
    
    
    // buscar profesores por especialidad
    public List<Profesor> buscarPorEspecialidad(String esp) {
        String e = esp.toLowerCase();
        return listar().stream()
                .filter(p -> p.getEspecialidad().toLowerCase().contains(e))
                .collect(Collectors.toList());
    }
    
}
