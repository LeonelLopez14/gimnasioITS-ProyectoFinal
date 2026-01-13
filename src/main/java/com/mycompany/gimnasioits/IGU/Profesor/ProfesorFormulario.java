
package com.mycompany.gimnasioits.IGU.Profesor;

import com.mycompany.gimnasioits.Logica.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.net.URL;

public class ProfesorFormulario extends JFrame {

    private Profesor profesor;
    private final ServiciosProfesor service = new ServiciosProfesor();

    private JTextField txtCedula, txtNombre, txtHoras, txtSueldoBase;
    private JComboBox<String> cbTipo, cbTurno, cbArea;
    private JCheckBox chkZumba, chkAerobic, chkFuncional, chkKick, chkNatacion;
    private JPanel panelDisciplinas, panelSupervisor;

    public ProfesorFormulario(Profesor profesor) {
        this.profesor = profesor;
        setTitle(profesor == null ? "ITS GIM - Registro de Staff" : "ITS GIM - Editar Staff");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();

        if (profesor != null) {
            cargarDatos();
        }
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel(profesor == null ? "REGISTRO DE NUEVO PROFESOR" : "ACTUALIZACIÓN DE DOCENTE", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(20, 0, 20, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL IZQUIERDO  ---
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBackground(Color.WHITE);
        panelIzquierdo.setPreferredSize(new Dimension(250, 0));
        
        try {
            URL url = getClass().getResource("/imagenes/logo_ITS.png");
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(200, 120, Image.SCALE_SMOOTH);
                panelIzquierdo.add(new JLabel(new ImageIcon(img)), BorderLayout.NORTH);
            }
        } catch (Exception e) {}
        
        JTextArea txtInfo = new JTextArea("\n\n Información Salarial:\n El sueldo base se\n calcula sobre 40hs\n semanales.\n\n Bono del 10% para\n instructores con\n 5 disciplinas.");
        txtInfo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        txtInfo.setEditable(false);
        panelIzquierdo.add(txtInfo, BorderLayout.CENTER);
        add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL CENTRAL  ---
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Datos Básicos
        JPanel panelPrincipal = new JPanel(new GridLayout(5, 2, 10, 15));
        panelPrincipal.setBackground(colorFondo);
        
        txtCedula = new JTextField();
        txtNombre = new JTextField();
        txtHoras = new JTextField();
        txtSueldoBase = new JTextField();
        cbTipo = new JComboBox<>(new String[]{"", "Instructor", "ProfeNinhos", "Supervisor"});

        panelPrincipal.add(new JLabel("Cédula:")); panelPrincipal.add(txtCedula);
        panelPrincipal.add(new JLabel("Nombre Completo:")); panelPrincipal.add(txtNombre);
        panelPrincipal.add(new JLabel("Horas Semanales:")); panelPrincipal.add(txtHoras);
        panelPrincipal.add(new JLabel("Tipo de Personal:")); panelPrincipal.add(cbTipo);
        panelPrincipal.add(new JLabel("Sueldo Base (40hs):")); panelPrincipal.add(txtSueldoBase);

        panelCentral.add(panelPrincipal);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));

        
        initPanelesDinamicos(colorFondo);
        panelCentral.add(panelDisciplinas);
        panelCentral.add(panelSupervisor);

        add(panelCentral, BorderLayout.CENTER);

        // Logica de Visibilidad 
        cbTipo.addActionListener(e -> {
            String seleccion = (String) cbTipo.getSelectedItem();
            panelDisciplinas.setVisible("Instructor".equals(seleccion));
            panelSupervisor.setVisible("Supervisor".equals(seleccion));
            revalidate();
            repaint();
        });

        // --- PANEL INFERIOR  ---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setPreferredSize(new Dimension(120, 40));
        btnVolver.addActionListener(e -> {
            new ProfesorMenu().setVisible(true);
            this.dispose();
        });

        JButton btnGuardar = new JButton("Guardar Profesor");
        btnGuardar.setBackground(new Color(40, 167, 69)); 
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardar.setPreferredSize(new Dimension(160, 40));
        btnGuardar.addActionListener(e -> guardar());

        panelInferior.add(btnVolver);
        panelInferior.add(btnGuardar);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void initPanelesDinamicos(Color fondo) {
        // Panel de Disciplinas
        panelDisciplinas = new JPanel(new GridLayout(2, 3));
        panelDisciplinas.setBackground(fondo);
        panelDisciplinas.setBorder(BorderFactory.createTitledBorder(null, "Disciplinas del Instructor", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 12)));
        
        chkZumba = new JCheckBox("Zumba"); chkAerobic = new JCheckBox("Aerobic");
        chkFuncional = new JCheckBox("Funcional"); chkKick = new JCheckBox("Kickboxing");
        chkNatacion = new JCheckBox("Natación");
        
        panelDisciplinas.add(chkZumba); panelDisciplinas.add(chkAerobic);
        panelDisciplinas.add(chkFuncional); panelDisciplinas.add(chkKick);
        panelDisciplinas.add(chkNatacion);
        panelDisciplinas.setVisible(false);

        // Panel de Supervisor
        panelSupervisor = new JPanel(new GridLayout(2, 2, 5, 10));
        panelSupervisor.setBackground(fondo);
        panelSupervisor.setBorder(BorderFactory.createTitledBorder(null, "Área de Supervisión", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, new Font("Segoe UI", Font.BOLD, 12)));
        
        cbTurno = new JComboBox<>(new String[]{"Mañana", "Tarde"});
        cbArea = new JComboBox<>(new String[]{"Instructor", "ProfeNinhos", "Sala"});
        
        panelSupervisor.add(new JLabel("Turno:")); panelSupervisor.add(cbTurno);
        panelSupervisor.add(new JLabel("Área Asignada:")); panelSupervisor.add(cbArea);
        panelSupervisor.setVisible(false);
    }

    
    private void cargarDatos() {
        txtCedula.setText(profesor.getCedula());
        txtCedula.setEnabled(false);
        txtNombre.setText(profesor.getNombre());
        txtHoras.setText(String.valueOf(profesor.getHorasTrabajo()));
        txtSueldoBase.setText(String.valueOf(profesor.getSueldoBase()));
        
        String tipo = profesor.getClass().getSimpleName();
        cbTipo.setSelectedItem(tipo);
        cbTipo.setEnabled(false);

        if (profesor instanceof Instructor) {
            panelDisciplinas.setVisible(true);
        } else if (profesor instanceof Supervisor) {
            Supervisor s = (Supervisor) profesor;
            cbTurno.setSelectedItem(s.getTurno());
            cbArea.setSelectedItem(s.getAreaSupervisada());
            panelSupervisor.setVisible(true);
        }
    }

    private void guardar() {
        try {
            String tipo = cbTipo.getSelectedItem().toString();
            if (tipo.isEmpty()) throw new Exception("Debe seleccionar un tipo de profesor");

            boolean nuevo = (profesor == null);
            if (nuevo) {
                switch (tipo) {
                    case "Instructor": profesor = new Instructor(); break;
                    case "ProfeNinhos": profesor = new ProfesorNinhos(); break;
                    case "Supervisor": profesor = new Supervisor(); break;
                }
            }

            profesor.setCedula(txtCedula.getText());
            profesor.setNombre(txtNombre.getText());
            profesor.setHorasTrabajo(Integer.parseInt(txtHoras.getText()));
            profesor.setEspecialidad(tipo);
            profesor.setSueldoBase(Double.parseDouble(txtSueldoBase.getText()));

            if (profesor instanceof Instructor) {
                int contador = 0;
                if (chkZumba.isSelected()) contador++;
                if (chkAerobic.isSelected()) contador++;
                if (chkFuncional.isSelected()) contador++;
                if (chkKick.isSelected()) contador++;
                if (chkNatacion.isSelected()) contador++;
                ((Instructor) profesor).setCantidadDisciplinas(contador);
            } 
            else if (profesor instanceof Supervisor) {
                ((Supervisor) profesor).setTurno(cbTurno.getSelectedItem().toString());
                ((Supervisor) profesor).setAreaSupervisada(cbArea.getSelectedItem().toString());
            }

            if (nuevo) service.crear(profesor);
            else service.actualizar(profesor);

            JOptionPane.showMessageDialog(this, "Personal guardado correctamente");
            new ProfesorMenu().setVisible(true);
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}