
package com.mycompany.gimnasioits.persistencia;

import com.mycompany.gimnasioits.Logica.Instructor;
import com.mycompany.gimnasioits.Logica.Profesor;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;



public class ProfesorDAOImplementado extends DAOGenericoImplementado<Profesor> implements ProfesorDAO {
    

    public ProfesorDAOImplementado() {
        super(Profesor.class); 
    }

    @Override
    public List<Profesor> listar() {
        EntityManager em = JPAUtilidad.getEntityManager();
        Query q = em.createQuery("SELECT p FROM Profesor p"); 
        List<Profesor> lista = q.getResultList();
        em.close();
        return lista;
    }
   
}
