

package com.mycompany.gimnasioits;

import com.mycompany.gimnasioits.IGU.Principal.MenuPrincipal;

public class GimnasioITS {

public static void main(String[] args) {
    // Si ya hay una instancia corriendo, esta nueva se cierra
    if (System.getProperty("app.running") != null) {
        return; 
    }
    System.setProperty("app.running", "true");

    java.awt.EventQueue.invokeLater(() -> {
        new MenuPrincipal().setVisible(true);
    });
}
}
