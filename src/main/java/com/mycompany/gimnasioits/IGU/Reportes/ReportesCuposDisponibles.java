
package com.mycompany.gimnasioits.IGU.Reportes;


import com.mycompany.gimnasioits.Logica.Clase;
import com.mycompany.gimnasioits.Logica.ServiciosClase;
import com.mycompany.gimnasioits.Logica.ServiciosInscripcion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportesCuposDisponibles extends JFrame {

    private final ServiciosClase service = new ServiciosClase();
    private final ServiciosInscripcion inscripcionService = new ServiciosInscripcion();
    private JTable tabla;
    private DefaultTableModel modelo;

    public ReportesCuposDisponibles() {
        setTitle("ITS GIM - Estado de Ocupación de Salones");
        setSize(850, 500); 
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
        JLabel titulo = new JLabel("ESTADO ACTUAL DE CUPOS Y DISPONIBILIDAD", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- TABLA ---
        modelo = new DefaultTableModel(
               new String[]{"Actividad / Clase", "Cupo Máximo", "Alumnos Inscriptos", "Cupos Libres"}, 0
        ) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        
        tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new EmptyBorder(20, 30, 20, 30));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL INFERIOR ---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 30, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnActualizar = new JButton("Actualizar Datos");
        btnActualizar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnActualizar.addActionListener(e -> cargar());

        JButton btnVolver = new JButton("Volver al Menú de Reportes");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.setPreferredSize(new Dimension(230, 40));
        
        btnVolver.addActionListener(e -> {
            new ReportesMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(btnActualizar);
        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);

        cargar(); 
    }

    private void cargar() {
        modelo.setRowCount(0);
        List<Clase> lista = service.listar();
        
        for (Clase c : lista) {
            int inscriptos = inscripcionService.contarPorClase(c.getId());
            int maximo = c.getCupoMaximo();
            int disponibles = maximo - inscriptos; 
           
            modelo.addRow(new Object[]{
                c.getNombre(),
                maximo + " pers.",  
                inscriptos,   
                disponibles <= 0 ? "¡COMPLETO!" : disponibles
            });
        }
    }
}
