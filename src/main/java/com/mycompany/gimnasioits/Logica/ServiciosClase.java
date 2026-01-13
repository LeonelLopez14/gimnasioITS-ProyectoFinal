
package com.mycompany.gimnasioits.Logica;

import com.mycompany.gimnasioits.persistencia.ClaseDAO;
import com.mycompany.gimnasioits.persistencia.ClaseDAOImplementado;
import com.mycompany.gimnasioits.Logica.Clase;
import java.util.List;



public class ServiciosClase {
    
    private final ClaseDAO dao = new ClaseDAOImplementado();
    private final ServiciosInscripcion inscripcionServicio = new ServiciosInscripcion();
    
    //CRUD
    
    public void crear(Clase c)  {
        validarClase(c);  
        
    if (c.getId() == null || c.getId().isEmpty()) {
        String idGenerado = generarIdSimple(c.getNombre());
        c.setId(idGenerado);
    }
        
        dao.crear(c);
    }
            
    public Clase buscar(String id) {
        return dao.buscar(id);
    }
    
    public void actualizar(Clase c) {
        validarClase(c);
        dao.actualizar(c);
    }
    
    public void eliminar(Clase c) {
        dao.eliminar(c);
    }
    
  public List<Clase> listar(){
      
        List<Clase> clases = dao.listar();
        
        for (Clase c : clases) {
            int conteo = inscripcionServicio.contarPorClase(c.getId());
            
            c.setInscritosActuales(conteo); 
        }
        
        return clases;
    }
    
    // logica validar clases 
    private void validarClase(Clase c) {
        if (c.getNombre() == null || c.getNombre().isEmpty())
           throw new IllegalArgumentException("El nombre es obligatorio");
        if (c.getCupoMaximo() <= 0)
            throw new IllegalArgumentException("Cupo invalido");
        if (c.getInstructor() == null)
            throw new IllegalArgumentException("Debe asignar un instructor");
        
        Profesor p = c.getInstructor();
        if (p instanceof Supervisor) {
            Supervisor sup = (Supervisor) p;
            String areaClase = determinarAreaDeClase(c);
            if (sup.getAreaSupervisada().equals(areaClase)) {
                throw new IllegalStateException("Un supervisor de " + sup.getAreaSupervisada() + (" no puede dictar clases de esa misma área.")); 
            }
        }
    }
    
    private String determinarAreaDeClase(Clase c) {
    String nombre = c.getNombre().toLowerCase();

    if (nombre.contains("niño") || nombre.contains("ninho") || 
        nombre.contains("escolar") || nombre.contains("infantil") || 
        nombre.contains("liceal")) {
        return "ProfeNinhos";
    }


    if (nombre.contains("musculacion") || nombre.contains("pesas") || 
        nombre.contains("sala")) {
        return "Sala";
    }

    return "Instructor";
    }  
    
    // lista de clase por instructor
    public List<Clase> buscarClasesPorProfesor(String cedulaProf) {
        return listar().stream()
                .filter(cl -> cl.getInstructor().getCedula().equals(cedulaProf))
                .collect(java.util.stream.Collectors.toList());
    }
  
//metodo para generar un ID simple y legible    
private String generarIdSimple(String nombreClase) {
   
    String prefijo = nombreClase.length() >= 3 ? 
                     nombreClase.substring(0, 3).toUpperCase() : 
                     nombreClase.toUpperCase();

    Clase ultimaClase = dao.buscarUltimaClasePorNombre(nombreClase);
    
    int secuencia = 1;
    
    if (ultimaClase != null) {
        String ultimoId = ultimaClase.getId(); 
       
        try {
            String numStr = ultimoId.replaceAll("[^0-9]", ""); 
            if (!numStr.isEmpty()) {
                secuencia = Integer.parseInt(numStr) + 1;
            }
        } catch (NumberFormatException e) {
            secuencia = 1; 
        }
    }

    String secuenciaStr = String.format("%03d", secuencia);
    
    return prefijo + secuenciaStr; 
}
    
}
