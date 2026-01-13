
package com.mycompany.gimnasioits.persistencia;

import com.mycompany.gimnasioits.Logica.Inscripcion;
import java.util.List;


public interface InscripcionDAO {
    void crear(Inscripcion i);
    List<Inscripcion> listar();
    List<Inscripcion> buscarPorClase(String idClase);
    int contarPorClase(String idClase);
    int contarInscripcionExistente(String idSocio, String idClase);
}