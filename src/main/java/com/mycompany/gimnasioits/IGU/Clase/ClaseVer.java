
package com.mycompany.gimnasioits.IGU.Clase;

import com.mycompany.gimnasioits.Logica.Clase;
import com.mycompany.gimnasioits.Logica.Profesor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ClaseVer extends JDialog { 

    private Clase c;

    public ClaseVer(JFrame parent, Clase clase) {
        super(parent, true);
        this.c = clase;
        setTitle("ITS GIM - Detalle de Actividad");
        setSize(500, 550);
        setLocationRelativeTo(parent); 
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel("DETALLES DE LA CLASE", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL CENTRAL ---
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel panelFicha = new JPanel(new GridLayout(0, 1, 5, 15));
        panelFicha.setBackground(Color.WHITE);
        panelFicha.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(20, 20, 20, 20)
        ));

        // Datos de la clase
        panelFicha.add(crearFila("ID Sistema:", c.getId()));
        panelFicha.add(crearFila("Actividad:", c.getNombre()));
        panelFicha.add(crearFila("Horario:", (c.getHora() != null ? c.getHora().toString() + " hs" : "No asignado")));
        panelFicha.add(crearFila("Cupo Máximo:", c.getCupoMaximo() + " personas"));
        
        panelFicha.add(new JSeparator());

        // Datos del Instructor
        Profesor p = c.getInstructor();
        String nombreP = (p != null) ? p.getNombre() : "SIN INSTRUCTOR";
        String cedulaP = (p != null) ? p.getCedula() : "-";
        
        JLabel lblInstr = new JLabel("INSTRUCTOR ASIGNADO:");
        lblInstr.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblInstr.setForeground(new Color(100, 100, 100));
        panelFicha.add(lblInstr);
        
        panelFicha.add(crearFila("Nombre:", nombreP));
        panelFicha.add(crearFila("Documento:", cedulaP));

        panelCentral.add(panelFicha);
        add(panelCentral, BorderLayout.CENTER);

        // --- PANEL INFERIOR  ---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(new EmptyBorder(10, 0, 15, 0));

        JButton btnVolver = new JButton("Volver al Cronograma");
        btnVolver.setPreferredSize(new Dimension(200, 40));
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        
        btnVolver.addActionListener(e -> {
        System.out.println("DEBUG: Botón volver de ClaseVer presionado");
            this.dispose();
        });

        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);
         }

    private JPanel crearFila(String etiqueta, String valor) {
        JPanel f = new JPanel(new FlowLayout(FlowLayout.LEFT));
        f.setOpaque(false);
        JLabel l1 = new JLabel(etiqueta + " ");
        l1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel l2 = new JLabel(valor);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.add(l1);
        f.add(l2);
        return f;
    }
}
