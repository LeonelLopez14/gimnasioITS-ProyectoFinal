
package com.mycompany.gimnasioits.persistencia;

import com.mycompany.gimnasioits.Logica.Clase;


public interface ClaseDAO extends DAOGenerico<Clase> {
    
    public Clase buscarUltimaClasePorNombre(String nombreClase);
    
}
