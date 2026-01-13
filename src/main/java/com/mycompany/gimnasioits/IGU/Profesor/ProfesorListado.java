
package com.mycompany.gimnasioits.IGU.Profesor;

import com.mycompany.gimnasioits.Logica.Profesor;
import com.mycompany.gimnasioits.Logica.ServiciosProfesor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProfesorListado extends JFrame {

    private final ServiciosProfesor servicio = new ServiciosProfesor();
    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;

    public ProfesorListado() {
        setTitle("ITS GIM - Listado de Personal Docente");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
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

        JLabel titulo = new JLabel("GESTIÓN DE STAFF Y PROFESORES", SwingConstants.LEFT);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBusqueda.setOpaque(false);
        txtBuscar = new JTextField(15);
        JButton btnBuscar = new JButton("Filtrar Nombre");
        btnBuscar.addActionListener(e -> buscar());
        
        panelBusqueda.add(new JLabel("🔍 "));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        panelSuperior.add(titulo, BorderLayout.WEST);
        panelSuperior.add(panelBusqueda, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL CENTRAL  ---
        modelo = new DefaultTableModel(
                new String[]{"Cédula", "Nombre", "Especialidad", "Horas Sem.", "Categoría"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new EmptyBorder(20, 25, 20, 25));
        scrollPane.getViewport().setBackground(Color.WHITE);
        add(scrollPane, BorderLayout.CENTER);

        // --- PANEL INFERIOR---
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(new EmptyBorder(10, 25, 15, 25));

        
        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelAcciones.setOpaque(false);
        
        JButton btnNuevo = new JButton("Nuevo Registro");
        JButton btnEditar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Dar de Baja");
        JButton btnVer = new JButton("Ver Ficha/Sueldo");
        
        btnEliminar.setForeground(new Color(200, 0, 0));
        btnVer.setFont(new Font("Segoe UI", Font.BOLD, 12));

        panelAcciones.add(btnNuevo);
        panelAcciones.add(btnEditar);
        panelAcciones.add(btnEliminar);
        panelAcciones.add(btnVer);

        
        JButton btnVolver = new JButton("Volver al Menú Staff");
        btnVolver.addActionListener(e -> {
            new ProfesorMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(panelAcciones, BorderLayout.CENTER);
        panelInferior.add(btnVolver, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        
        btnNuevo.addActionListener(e -> { new ProfesorFormulario(null).setVisible(true); this.dispose(); });
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());
        btnVer.addActionListener(e -> ver());
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        List<Profesor> lista = servicio.listar();
        for (Profesor p : lista) {
            modelo.addRow(new Object[]{
                    p.getCedula(),
                    p.getNombre(),
                    p.getEspecialidad(),
                    p.getHorasTrabajo(),
                    p.getClass().getSimpleName()
            });
        }
    }

    private void buscar() {
        String filtro = txtBuscar.getText().toLowerCase();
        modelo.setRowCount(0);
        List<Profesor> lista = servicio.listar();
        for (Profesor p : lista) {
            if (p.getNombre().toLowerCase().contains(filtro)) {
                modelo.addRow(new Object[]{
                        p.getCedula(), p.getNombre(), p.getEspecialidad(),
                        p.getHorasTrabajo(), p.getClass().getSimpleName()
                });
            }
        }
    }

    private Profesor getSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un docente de la lista");
            return null;
        }
        String cedula = tabla.getValueAt(fila, 0).toString();
        return servicio.buscar(cedula);
    }

    private void editar() {
        Profesor p = getSeleccionado();
        if (p != null) {
            new ProfesorFormulario(p).setVisible(true);
            this.dispose();
        }
    }

private void ver() {
    Profesor p = getSeleccionado();
    if (p != null) {
        new ProfesorVer(p).setVisible(true);
        this.dispose(); 
    }
}

    private void eliminar() {
        Profesor p = getSeleccionado();
        if (p == null) return;
        int op = JOptionPane.showConfirmDialog(this, "¿Desea eliminar permanentemente a " + p.getNombre() + "?", "Confirmar Baja", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            servicio.eliminar(p);
            cargarTabla();
        }
    }
}
