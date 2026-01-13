
package com.mycompany.gimnasioits.persistencia;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class JPAUtilidad {
   
    //Asignacion de la persitence unit
    private static final  String PU = "GimnasioPU";
    private static EntityManagerFactory emf;
    
    //creacion de la EMF para manejar la BD
    static EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory(PU);
        }
        return emf.createEntityManager();
    }
}
