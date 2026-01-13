
package com.mycompany.gimnasioits.persistencia;

import com.mycompany.gimnasioits.Logica.Inscripcion;
import static com.mycompany.gimnasioits.persistencia.JPAUtilidad.getEntityManager;
import java.util.List;
import javax.persistence.EntityManager;


public class InscripcionDAOImplementado extends DAOGenericoImplementado<Inscripcion> implements InscripcionDAO {

    public InscripcionDAOImplementado() {
        super(Inscripcion.class);
    }

    @Override
    public List<Inscripcion> buscarPorClase(String idClase) {
        EntityManager em = getEntityManager();
        return em.createQuery(
            "SELECT i FROM Inscripcion i WHERE i.clase.id = :id",
            Inscripcion.class)
            .setParameter("id", idClase)
            .getResultList();
    }
    @Override
public int contarPorClase(String idClase) {
    EntityManager em = getEntityManager();
    Long total = em.createQuery(
        "SELECT COUNT(i) FROM Inscripcion i WHERE i.clase.id = :id",
        Long.class)
        .setParameter("id", idClase)
        .getSingleResult();
        return total.intValue();
}

@Override
public int contarInscripcionExistente(String idSocio, String idClase) {
    EntityManager em = getEntityManager();
    
    Long total = em.createQuery(
        "SELECT COUNT(i) FROM Inscripcion i WHERE i.socio.id = :idSocio AND i.clase.id = :idClase",
        Long.class)
        .setParameter("idSocio", idSocio) 
        .setParameter("idClase", idClase)
        .getSingleResult();
        
    return total.intValue();
}

}
