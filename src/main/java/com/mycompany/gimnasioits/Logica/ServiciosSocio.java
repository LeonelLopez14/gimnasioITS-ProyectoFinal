
package com.mycompany.gimnasioits.Logica;

import com.mycompany.gimnasioits.persistencia.SocioDAO;
import com.mycompany.gimnasioits.persistencia.SocioDAOImplementado;
import com.mycompany.gimnasioits.Logica.Socio;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;



public class ServiciosSocio {
    
    private final SocioDAO dao = new SocioDAOImplementado();
    
    // CRUD 
   public void crear(Socio socio) {
       validarSocio(socio);
       dao.crear(socio);
   }
  
public Socio buscar(String cedula) {
    return dao.buscar(cedula); 
}
   
   public void actualizar(Socio socio) {
       validarSocio(socio);
       dao.actualizar(socio);
   }
   
   public void eliminar(Socio socio) {
       dao.eliminar(socio);
   }
   
   public List<Socio> listar() {
       return dao.listar();
   }
   
   // Logica para validar
   private void validarSocio(Socio s) {
       
       if (s.getCedula() == null || s.getCedula().isEmpty())
           throw new IllegalArgumentException("La cedula es obligatoria");
       if (s.getNombre() == null || s.getNombre().isEmpty())
           throw new IllegalArgumentException("El nombre es obligatorio");
       if (s.getTipo() == null)
           throw new IllegalArgumentException("Debe seleccionar el tipo de socio");
       if (s.getInicioMensualidad() == null)
           s.setInicioMensualidad(LocalDate.now()); 
   }
   
   //reportes
   
   //socios con membresia vencida (30 dias)
   public List<Socio> sociosMembresiaVencida() {
       LocalDate hoy = LocalDate.now();
       return listar().stream()
               .filter(s -> s.getInicioMensualidad().plusDays(30).isBefore(hoy))
               .collect(Collectors.toList());
   }
   
   //metodo para buscvar por nombre
   public List<Socio> buscarPorNombre(String texto) {
       String t = texto.toLowerCase();
       return listar().stream()
               .filter(s -> s.getNombre().toLowerCase().contains(t))
               .collect(Collectors.toList());
   }
}
