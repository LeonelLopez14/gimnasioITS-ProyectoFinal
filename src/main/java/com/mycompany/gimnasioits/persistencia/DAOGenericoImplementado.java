
package com.mycompany.gimnasioits.persistencia;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;


public abstract class DAOGenericoImplementado<T> implements DAOGenerico<T> {
    
    private final Class<T> entityClass;

    public DAOGenericoImplementado(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
    
    //metodo crear para cualquier entidad
    @Override
    public void crear(T entity) {
        
        EntityManager em = JPAUtilidad.getEntityManager();
        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
        em.close();
        
    }
    
    //metodo buscar para cualquier entidad segun su ID(pk)
    @Override
    public T buscar(Object id) {
        
        EntityManager em = JPAUtilidad.getEntityManager();
        T obj = em.find(entityClass, id);
        em.close();
        return obj;
        
    }
    
    //metodo actualizar para cualquier entidad
    @Override
    public void actualizar(T entity) {
        
        EntityManager em = JPAUtilidad.getEntityManager();
        em.getTransaction().begin();
        em.merge(entity);
        em.getTransaction().commit();
        em.close();
        
    }
    
    //metodo eliminar para cualquier entidad
    @Override
    public void eliminar(T entity) {
        
        EntityManager em = JPAUtilidad.getEntityManager();
        em.getTransaction().begin();
        em.remove(em.merge(entity));
        em.getTransaction().commit();
        em.close();
        
    }
    
    @Override
    public List<T> listar() {
        EntityManager em = JPAUtilidad.getEntityManager();
        Query q = em.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e");
        List<T> lista = q.getResultList();
        em.close();
        return lista;
    }
    
}
