
package com.mycompany.gimnasioits.IGU.Socio;


import com.mycompany.gimnasioits.Logica.ServiciosSocio;
import com.mycompany.gimnasioits.Logica.Socio;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SocioListado extends JFrame {

    private final ServiciosSocio service = new ServiciosSocio();
    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;

    public SocioListado() {
        setTitle("ITS GIM - Listado de Socios");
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

        // --- PANEL SUPERIOR  ---
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(33, 37, 41));
        panelSuperior.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel titulo = new JLabel("LISTADO DE SOCIOS REGISTRADOS", SwingConstants.LEFT);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBusqueda.setOpaque(false);
        txtBuscar = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar por Nombre");
        btnBuscar.addActionListener(e -> buscar());
        
        panelBusqueda.add(new JLabel("🔍 "));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        panelSuperior.add(titulo, BorderLayout.WEST);
        panelSuperior.add(panelBusqueda, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL CENTRAL---
        modelo = new DefaultTableModel(new String[]{"Cédula", "Nombre", "Tipo de Membresía"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; } 
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane panelCentral = new JScrollPane(tabla);
        panelCentral.setBorder(new EmptyBorder(20, 20, 20, 20));
        panelCentral.getViewport().setBackground(Color.WHITE);
        add(panelCentral, BorderLayout.CENTER);

        // --- PANEL INFERIOR  ---
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(Color.WHITE);
        panelInferior.setBorder(new EmptyBorder(10, 20, 10, 20));

       
        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelAcciones.setOpaque(false);
        
        JButton btnNuevo = new JButton("Añadir Nuevo");
        JButton btnEditar = new JButton("Editar Selección");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnVer = new JButton("Ver Ficha");
        
        
        btnEliminar.setForeground(Color.RED);
        btnVer.setFont(new Font("Segoe UI", Font.BOLD, 12));

        panelAcciones.add(btnNuevo);
        panelAcciones.add(btnEditar);
        panelAcciones.add(btnEliminar);
        panelAcciones.add(btnVer);

        
        JButton btnVolver = new JButton("Volver al Menú");
        btnVolver.addActionListener(e -> {
            new SocioMenu().setVisible(true);
            this.dispose();
        });

        panelInferior.add(panelAcciones, BorderLayout.CENTER);
        panelInferior.add(btnVolver, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        
        btnNuevo.addActionListener(e -> { new SocioFormulario(null).setVisible(true); this.dispose(); });
        btnEditar.addActionListener(e -> editarSocio());
        btnEliminar.addActionListener(e -> eliminarSocio());
        btnVer.addActionListener(e -> verSocio());
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        List<Socio> lista = service.listar();
        for (Socio s : lista) {
            modelo.addRow(new Object[]{ s.getCedula(), s.getNombre(), s.getTipo() });
        }
    }

    private void buscar() {
        modelo.setRowCount(0);
        String filtro = txtBuscar.getText().trim();
        List<Socio> lista = filtro.isEmpty() ? service.listar() : service.buscarPorNombre(filtro);
        for (Socio s : lista) {
            modelo.addRow(new Object[]{ s.getCedula(), s.getNombre(), s.getTipo() });
        }
    }

    private void editarSocio() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) { JOptionPane.showMessageDialog(this, "Por favor, seleccione un socio de la tabla"); return; }
        String cedula = tabla.getValueAt(fila, 0).toString();
        Socio s = service.buscar(cedula);
        new SocioFormulario(s).setVisible(true);
        this.dispose();
    }

    private void verSocio() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) { JOptionPane.showMessageDialog(this, "Seleccione un socio para ver su ficha médica"); return; }
        String cedula = tabla.getValueAt(fila, 0).toString();
        Socio s = service.buscar(cedula);
        new SocioVer(s).setVisible(true);
    }

    private void eliminarSocio() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) { JOptionPane.showMessageDialog(this, "Seleccione el socio que desea dar de baja"); return; }
        String cedula = tabla.getValueAt(fila, 0).toString();
        Socio s = service.buscar(cedula);
        int op = JOptionPane.showConfirmDialog(this, "¿Está seguro que desea eliminar al socio " + s.getNombre() + "?", "Confirmar Baja", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            service.eliminar(s);
            cargarTabla();
        }
    }
}