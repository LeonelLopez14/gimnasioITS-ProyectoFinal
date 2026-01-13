
package com.mycompany.gimnasioits.IGU.Clase;


import com.mycompany.gimnasioits.Logica.Clase;
import com.mycompany.gimnasioits.Logica.ServiciosClase;
import com.mycompany.gimnasioits.Logica.ServiciosInscripcion;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClaseListado extends JFrame {
    
    
    private final ServiciosClase claseService = new ServiciosClase();
    private final ServiciosInscripcion inscripcionService = new ServiciosInscripcion(); 
    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    
    

    public ClaseListado() {

    setTitle("ITS GIM - Cronograma de Clases"); 
    setSize(950, 600); 
    setLocationRelativeTo(null);
    
   
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
    
    for (java.awt.event.WindowListener wl : getWindowListeners()) {
        removeWindowListener(wl);
    }

    iniciarIGU();
    cargarTabla();

    }
    
    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(33, 37, 41));
        panelSuperior.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel titulo = new JLabel("CRONOGRAMA DE ACTIVIDADES", SwingConstants.LEFT);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBusqueda.setOpaque(false);
        txtBuscar = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar Clase");
        btnBuscar.addActionListener(e -> buscar());
        
        panelBusqueda.add(new JLabel("🔍 "));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        panelSuperior.add(titulo, BorderLayout.WEST);
        panelSuperior.add(panelBusqueda, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL CENTRAL  ---
        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Hora", "Cupo Máx.", "Disponibles", "Instructor"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        
        tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new EmptyBorder(20, 25, 20, 25));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL INFERIOR ---
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(new EmptyBorder(10, 25, 15, 25));

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelAcciones.setOpaque(false);
        
        JButton btnNuevo = new JButton("Nueva Actividad");
        JButton btnEditar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnVerDetalle = new JButton("Ver Detalles");
        
        btnEliminar.setForeground(new Color(200, 0, 0));
        
        panelAcciones.add(btnNuevo);
        panelAcciones.add(btnEditar);
        panelAcciones.add(btnEliminar);
        panelAcciones.add(btnVerDetalle);

        JButton btnVolver = new JButton("Volver al Menú Clases");
        btnVolver.addActionListener(e -> {
            new ClaseMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(panelAcciones, BorderLayout.CENTER);
        panelInferior.add(btnVolver, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        btnNuevo.addActionListener(e -> { new ClaseFormulario(null).setVisible(true); this.dispose(); });
        btnEditar.addActionListener(e -> editar());
        btnVerDetalle.addActionListener(e -> ver());
        btnEliminar.addActionListener(e -> eliminar());
    }

public void cargarTabla() {
    modelo.setRowCount(0);
    List<Clase> lista = claseService.listar();
    for (Clase c : lista) {
        String instr = c.getInstructor() != null ? c.getInstructor().getNombre() : "Sin asignar";

        int inscriptos = inscripcionService.contarPorClase(c.getId()); 
        int disponibles = c.getCupoMaximo() - inscriptos;

        modelo.addRow(new Object[]{
            c.getId(), 
            c.getNombre(), 
            c.getHora() != null ? c.getHora() : "Por definir",
            c.getCupoMaximo(),
            disponibles, 
            instr
        });
    }
}

private void buscar() {
    String filtro = txtBuscar.getText().trim().toLowerCase();
    modelo.setRowCount(0);
    
    List<Clase> lista = claseService.listar().stream()
            .filter(c -> c.getNombre().toLowerCase().contains(filtro))
            .toList();

    for (Clase c : lista) {
        String instr = (c.getInstructor() != null) ? c.getInstructor().getNombre() : "-";
        
        int inscriptos = inscripcionService.contarPorClase(c.getId());
        int disponibles = c.getCupoMaximo() - inscriptos;
        
        modelo.addRow(new Object[]{ 
            c.getId(), 
            c.getNombre(), 
            (c.getHora() != null ? c.getHora() : "Por definir"), 
            c.getCupoMaximo(), 
            disponibles, 
            instr 
        });
    }
}

    private Clase getSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una clase de la lista");
            return null;
        }
        String id = tabla.getValueAt(fila, 0).toString();
        return claseService.buscar(id);
    }

    private void editar() {
        Clase c = getSeleccionada();
        if (c != null) {
            new ClaseFormulario(c).setVisible(true);
            this.dispose();
        }
    }

private void ver() {
    Clase c = getSeleccionada();
    if (c != null) {
        ClaseVer cv = new ClaseVer(this, c);
        cv.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                System.out.println("DEBUG: Cerrado el detalle. Refrescando...");
                cargarTabla();
            }
        });
        cv.setVisible(true);
    }
}

    private void eliminar() {
        Clase c = getSeleccionada();
        if (c == null) return;
        int op = JOptionPane.showConfirmDialog(this, "¿Eliminar la clase " + c.getNombre() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            claseService.eliminar(c);
            cargarTabla();
        }
    }
    

}