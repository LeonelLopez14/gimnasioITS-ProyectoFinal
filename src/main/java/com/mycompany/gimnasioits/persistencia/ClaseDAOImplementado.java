
package com.mycompany.gimnasioits.persistencia;

import com.mycompany.gimnasioits.Logica.Clase;
import static com.mycompany.gimnasioits.persistencia.JPAUtilidad.getEntityManager;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;


public class ClaseDAOImplementado extends DAOGenericoImplementado<Clase> implements ClaseDAO {

    public ClaseDAOImplementado() {
        super(Clase.class);
    }
   
    @Override
public Clase buscarUltimaClasePorNombre(String nombreClase) {
    EntityManager em = getEntityManager();
    try {
        return em.createQuery(
            "SELECT c FROM Clase c WHERE c.nombre LIKE :nombre ORDER BY c.id DESC", Clase.class)
            .setParameter("nombre", nombreClase + "%") 
            .setMaxResults(1)
            .getSingleResult();
    } catch (NoResultException e) {
        return null; 
    } finally {
        if (em != null && em.isOpen()) {
             em.close();
        }
    }
}

}
