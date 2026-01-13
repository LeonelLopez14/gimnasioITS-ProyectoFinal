
package com.mycompany.gimnasioits.persistencia;

import java.util.List;


public interface DAOGenerico<T> {
    
    //creacion de metodos CRUD que todas clases pueden usar
    
    void crear(T entity);
    
    T buscar(Object id);
    
    void actualizar (T entity);
    
    void eliminar(T entity);
    
    List<T> listar();
    
}
