
package com.mycompany.gimnasioits.IGU.Clase;


import com.mycompany.gimnasioits.Logica.Clase;
import com.mycompany.gimnasioits.Logica.Instructor;
import com.mycompany.gimnasioits.Logica.Profesor;
import com.mycompany.gimnasioits.Logica.ServiciosClase;
import com.mycompany.gimnasioits.Logica.ServiciosProfesor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;
import java.time.LocalTime;
import java.util.List;

public class ClaseFormulario extends JFrame {

    private Clase clase;
    private final ServiciosClase claseService = new ServiciosClase();
    private final ServiciosProfesor profesorService = new ServiciosProfesor();

    private JTextField txtNombre, txtHora, txtCupo;
    private JComboBox<Profesor> cbProfesor;

    public ClaseFormulario(Clase clase) {
        this.clase = clase;
        setTitle(clase == null ? "ITS GIM - Programar Actividad" : "ITS GIM - Editar Actividad");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        iniciarIGU();
        if (clase != null) cargarDatos();
    }

    private void iniciarIGU() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel(clase == null ? "NUEVA ACTIVIDAD GRUPAL" : "MODIFICAR CLASE", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL LATERAL ---
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBackground(Color.WHITE);
        panelIzquierdo.setPreferredSize(new Dimension(220, 0));
        
        try {
            URL url = getClass().getResource("/imagenes/logo_ITS.png");
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(180, 100, Image.SCALE_SMOOTH);
                panelIzquierdo.add(new JLabel(new ImageIcon(img)), BorderLayout.NORTH);
            }
        } catch (Exception e) {}
        
        JTextArea txtInfo = new JTextArea("\n  Configuración:\n  - Cupo máx: 30 pers.\n  - Formato hora: 24hs\n  - Solo instructores\n    autorizados.");
        txtInfo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        txtInfo.setEditable(false);
        panelIzquierdo.add(txtInfo, BorderLayout.CENTER);
        add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL CENTRAL ---
        JPanel panelCentro = new JPanel(new GridLayout(4, 2, 10, 30));
        panelCentro.setBackground(colorFondo);
        panelCentro.setBorder(new EmptyBorder(40, 40, 40, 40));

        txtNombre = new JTextField();
        txtHora = new JTextField();
        txtCupo = new JTextField("30"); 
        cbProfesor = new JComboBox<>();

        cargarComboProfesores();

        panelCentro.add(new JLabel("Nombre de la Clase:")); panelCentro.add(txtNombre);
        panelCentro.add(new JLabel("Horario (HH:mm):")); panelCentro.add(txtHora);
        panelCentro.add(new JLabel("Cupo de Alumnos:")); panelCentro.add(txtCupo);
        panelCentro.add(new JLabel("Instructor Asignado:")); panelCentro.add(cbProfesor);

        add(panelCentro, BorderLayout.CENTER);

        // --- PANEL INFERIOR  ---
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        panelInferior.setBackground(Color.WHITE);

        JButton btnVolver = new JButton("Cancelar y Volver");
        btnVolver.addActionListener(e -> {
            new ClaseMenu().setVisible(true);
            this.dispose();
        });

        JButton btnGuardar = new JButton("Guardar Clase");
        btnGuardar.setBackground(new Color(40, 167, 69));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGuardar.setPreferredSize(new Dimension(150, 40));
        btnGuardar.addActionListener(e -> guardar());

        panelInferior.add(btnVolver);
        panelInferior.add(btnGuardar);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void cargarComboProfesores() {
        List<Profesor> profes = profesorService.listar();
        DefaultComboBoxModel<Profesor> model = new DefaultComboBoxModel<>();
        for (Profesor p : profes) model.addElement(p);
        cbProfesor.setModel(model);
        cbProfesor.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Profesor) {
                    Profesor pr = (Profesor) value;
                    setText(pr.getNombre() + " (" + pr.getClass().getSimpleName() + ")");
                }
                return this;
            }
        });
    }

    private void cargarDatos() {
        txtNombre.setText(clase.getNombre());
        txtHora.setText(clase.getHora() != null ? clase.getHora().toString() : "");
        txtCupo.setText(String.valueOf(clase.getCupoMaximo()));
        
        Profesor instr = clase.getInstructor();
        if (instr != null) {
            for (int i = 0; i < cbProfesor.getItemCount(); i++) {
                if (cbProfesor.getItemAt(i).getCedula().equals(instr.getCedula())) {
                    cbProfesor.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void guardar() {
        try {
            if (txtNombre.getText().isEmpty()) throw new Exception("El nombre es obligatorio");
            
            boolean nuevo = (clase == null);
            if (nuevo) clase = new Clase();

            clase.setNombre(txtNombre.getText().trim());
            String horaStr = txtHora.getText().trim();
            if (!horaStr.isEmpty()) {
                clase.setHora(LocalTime.parse(horaStr));
            }

            int cupo = Integer.parseInt(txtCupo.getText().trim());
            if (cupo > 30) throw new Exception("El cupo no puede superar las 30 personas");
            clase.setCupoMaximo(cupo);

            Instructor p = (Instructor) cbProfesor.getSelectedItem();
            clase.setInstructor(p);

            if (nuevo) claseService.crear(clase);
            else claseService.actualizar(clase);

            JOptionPane.showMessageDialog(this, "La actividad ha sido programada.");
            new ClaseMenu().setVisible(true);
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
