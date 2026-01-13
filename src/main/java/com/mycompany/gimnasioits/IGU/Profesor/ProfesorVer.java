
package com.mycompany.gimnasioits.IGU.Profesor;


import com.mycompany.gimnasioits.Logica.Instructor;
import com.mycompany.gimnasioits.Logica.Profesor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.net.URL;

public class ProfesorVer extends JFrame {

    private Profesor p;

    public ProfesorVer(Profesor profesor) {
        this.p = profesor;
        setTitle("ITS GIM - Detalle de Docente y Liquidación");
        setSize(550, 650);
        setLocationRelativeTo(null);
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
        JLabel titulo = new JLabel("FICHA DOCENTE Y CÁLCULO SALARIAL", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- LOGICA DE CÁLCULOS ---
        double base = p.getSueldoBase();
        double horas = p.getHorasTrabajo();
        double proporcional = (base / 40) * horas;
        double bono = 0;
        String mensajeBono = "No aplica";

        if (p instanceof Instructor) {
            Instructor inst = (Instructor) p;
            if (inst.getCantidadDisciplinas() == 5) {
                bono = proporcional * 0.10;
                mensajeBono = "SÍ (10% sobre $" + String.format("%.2f", proporcional) + ")";
            }
        }
        double total = proporcional + bono;

        // --- PANEL CENTRAL ---
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(20, 40, 20, 40));

        
        JPanel panelFicha = new JPanel(new GridLayout(0, 1, 5, 8));
        panelFicha.setBackground(Color.WHITE);
        panelFicha.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(20, 20, 20, 20)
        ));

        panelFicha.add(crearFila("Cédula:", p.getCedula()));
        panelFicha.add(crearFila("Nombre:", p.getNombre()));
        panelFicha.add(crearFila("Categoría:", p.getClass().getSimpleName()));
        panelFicha.add(crearFila("Horas semanales:", String.valueOf(horas) + " hs"));
        
        if (p instanceof Instructor) {
            panelFicha.add(crearFila("Disciplinas:", String.valueOf(((Instructor)p).getCantidadDisciplinas())));
            panelFicha.add(crearFila("Bono por 5 disciplinas:", mensajeBono));
        }

        panelFicha.add(new JSeparator());

        panelFicha.add(crearFila("Sueldo Base (40hs):", "$" + String.format("%.2f", base)));
        panelFicha.add(crearFila("Sueldo Proporcional:", "$" + String.format("%.2f", proporcional)));
        
        JLabel lblTotal = new JLabel("SUELDO NETO A COBRAR: $" + String.format("%.2f", total));
        lblTotal.setForeground(new Color(0, 51, 153)); // Azul profesional
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTotal.setBorder(new EmptyBorder(10, 0, 0, 0));
        panelFicha.add(lblTotal);

        panelCentral.add(panelFicha);
        add(panelCentral, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSur.setBackground(Color.WHITE);
        panelSur.setBorder(new EmptyBorder(10, 0, 10, 0));

        JButton btnVolver = new JButton("Volver al Listado");
        btnVolver.setPreferredSize(new Dimension(200, 40));
        btnVolver.addActionListener(e -> {
            new ProfesorListado().setVisible(true);
            this.dispose();
        });

        panelSur.add(btnVolver);
        add(panelSur, BorderLayout.SOUTH);
    }

    private JPanel crearFila(String titulo, String valor) {
        JPanel f = new JPanel(new FlowLayout(FlowLayout.LEFT));
        f.setOpaque(false);
        JLabel l1 = new JLabel(titulo + " ");
        l1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel l2 = new JLabel(valor);
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.add(l1);
        f.add(l2);
        return f;
    }
}