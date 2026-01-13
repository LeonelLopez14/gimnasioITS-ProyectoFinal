
package com.mycompany.gimnasioits.IGU.Socio;



import com.mycompany.gimnasioits.Logica.ServiciosSocio;
import com.mycompany.gimnasioits.Logica.Socio;
import com.mycompany.gimnasioits.Logica.TipoDeSocio;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;

public class SocioFormulario extends JFrame {

    private Socio socio;
    private final ServiciosSocio service = new ServiciosSocio();

    private JTextField txtCedula, txtNombre, txtDireccion, txtTelefono, txtEmail;
    private JComboBox<TipoDeSocio> cbTipo;

    public SocioFormulario(Socio socio) {
        this.socio = socio;
        setTitle(socio == null ? "ITS GIM - Nuevo Socio" : "ITS GIM - Editar Socio");
        setSize(800, 600); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initUI();
        if (socio != null) cargarDatos();
    }

    private void initUI() {
        Color colorFondo = new Color(245, 245, 245);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR ---
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(33, 37, 41));
        JLabel titulo = new JLabel(socio == null ? "REGISTRO DE SOCIO" : "EDICIÓN DE SOCIO", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(20, 0, 20, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL IZQUIERDO ---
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
        
        JTextArea txtAyuda = new JTextArea("\n\n Recuerde que según el reglamento,\n los tipos de socio son:\n - Adulto (18+)\n - Liceal (13-17)\n - Escolar (6-12)\n - Preescolar (3-5)");
        txtAyuda.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        txtAyuda.setEditable(false);
        panelIzquierdo.add(txtAyuda, BorderLayout.CENTER);
        add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL CENTRAL  ---
        JPanel panelCentral= new JPanel(new GridLayout(7, 2, 10, 20));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(40, 40, 40, 40));

        txtCedula = new JTextField();
        txtNombre = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();
        txtEmail = new JTextField();
        cbTipo = new JComboBox<>(TipoDeSocio.values());

        panelCentral.add(crearEtiqueta("Cédula:"));
        panelCentral.add(txtCedula);
        panelCentral.add(crearEtiqueta("Nombre Completo:"));
        panelCentral.add(txtNombre);
        panelCentral.add(crearEtiqueta("Dirección:"));
        panelCentral.add(txtDireccion);
        panelCentral.add(crearEtiqueta("Teléfono:"));
        panelCentral.add(txtTelefono);
        panelCentral.add(crearEtiqueta("Email:"));
        panelCentral.add(txtEmail);
        panelCentral.add(crearEtiqueta("Categoría:"));
        panelCentral.add(cbTipo);

        add(panelCentral, BorderLayout.CENTER);

        // --- PANEL INFERIOR ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        panelBotones.setBackground(Color.WHITE);

        JButton btnVolver = new JButton("Volver");
        btnVolver.setPreferredSize(new Dimension(120, 40));
        btnVolver.addActionListener(e -> {
            new SocioMenu().setVisible(true);
            this.dispose();
        });

        JButton btnGuardar = new JButton("Guardar Datos");
        btnGuardar.setBackground(new Color(0, 123, 255));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardar.setPreferredSize(new Dimension(150, 40));
        btnGuardar.addActionListener(e -> guardar());

        panelBotones.add(btnVolver);
        panelBotones.add(btnGuardar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel lb = new JLabel(texto);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return lb;
    }

    private void cargarDatos() {
        txtCedula.setText(socio.getCedula());
        txtCedula.setEnabled(false); 
        txtNombre.setText(socio.getNombre());
        txtDireccion.setText(socio.getDireccion());
        txtTelefono.setText(socio.getTelefono());
        txtEmail.setText(socio.getEmail());
        cbTipo.setSelectedItem(socio.getTipo());
    }

    private void guardar() {
        try {
            if (socio == null) socio = new Socio();
            socio.setCedula(txtCedula.getText());
            socio.setNombre(txtNombre.getText());
            socio.setDireccion(txtDireccion.getText());
            socio.setTelefono(txtTelefono.getText());
            socio.setEmail(txtEmail.getText());
            socio.setTipo((TipoDeSocio) cbTipo.getSelectedItem());

            if (txtCedula.isEnabled()) service.crear(socio);
            else service.actualizar(socio);

            JOptionPane.showMessageDialog(this, "Datos guardados exitosamente.");
            new SocioMenu().setVisible(true);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }
}
