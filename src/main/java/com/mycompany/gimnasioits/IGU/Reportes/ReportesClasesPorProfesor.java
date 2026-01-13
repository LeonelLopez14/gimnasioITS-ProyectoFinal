
package com.mycompany.gimnasioits.IGU.Reportes;


import com.mycompany.gimnasioits.Logica.Clase;
import com.mycompany.gimnasioits.Logica.Profesor;
import com.mycompany.gimnasioits.Logica.ServiciosClase;
import com.mycompany.gimnasioits.Logica.ServiciosProfesor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ReportesClasesPorProfesor extends JFrame {

    private final ServiciosProfesor profesorService = new ServiciosProfesor();
    private final ServiciosClase claseService = new ServiciosClase();

    private JComboBox<Profesor> cbProfesores;
    private JTable tabla;
    private DefaultTableModel modelo;

    public ReportesClasesPorProfesor() {
        setTitle("ITS GIM - Carga Horaria por Docente");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR---
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(33, 37, 41));
        panelSuperior.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel titulo = new JLabel("CLASES ASIGNADAS POR PROFESOR", SwingConstants.LEFT);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        
        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFiltro.setOpaque(false);
        
        cbProfesores = new JComboBox<>();
        for (Profesor p : profesorService.listar()) cbProfesores.addItem(p);
        
       
        cbProfesores.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            return new DefaultListCellRenderer().getListCellRendererComponent(list, 
                    value != null ? value.getNombre() + " (" + value.getClass().getSimpleName() + ")" : "", 
                    index, isSelected, cellHasFocus);
        });

        JButton btnVer = new JButton("Generar Reporte");
        btnVer.setFont(new Font("Segoe UI", Font.BOLD, 12)); 
        btnVer.addActionListener(e -> cargar());

        panelFiltro.add(new JLabel("<html><font color='white'>Seleccionar Docente: </font></html>"));
        panelFiltro.add(cbProfesores);
        panelFiltro.add(btnVer);

        panelSuperior.add(titulo, BorderLayout.WEST);
        panelSuperior.add(panelFiltro, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // --- TABLA DE RESULTADOS ---
        modelo = new DefaultTableModel(new String[]{"Actividad / Clase", "Horario", "Cupo Máximo"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        
        tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new EmptyBorder(20, 25, 20, 25));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL INFERIOR  ---
        JPanel panelInferior= new JPanel(new FlowLayout(FlowLayout.RIGHT, 25, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnVolver = new JButton("Volver al Menú de Reportes");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13)); // BOLD solicitado
        btnVolver.setPreferredSize(new Dimension(220, 40));
        
        btnVolver.addActionListener(e -> {
            new ReportesMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(btnVolver);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargar() {
        modelo.setRowCount(0);
        Profesor p = (Profesor) cbProfesores.getSelectedItem();
        
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un profesor");
            return;
        }

        List<Clase> lista = claseService.buscarClasesPorProfesor(p.getCedula());
        
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El profesor no tiene clases asignadas actualmente.");
        }

        for (Clase c : lista) {
            modelo.addRow(new Object[]{
                    c.getNombre(),
                    (c.getHora() != null ? c.getHora().toString() + " hs" : "Sin definir"),
                    c.getCupoMaximo() + " personas"
            });
        }
    }
}
