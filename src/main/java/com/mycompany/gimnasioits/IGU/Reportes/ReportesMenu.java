
package com.mycompany.gimnasioits.IGU.Reportes;



import com.mycompany.gimnasioits.IGU.Principal.MenuPrincipal;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;

public class ReportesMenu extends JFrame {

    public ReportesMenu() {
        setTitle("ITS GIM - Centro de Reportes y Estadísticas");
        setSize(850, 550); 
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
        JLabel titulo = new JLabel("PANEL DE REPORTES Y ANALÍTICA", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(new EmptyBorder(20, 0, 20, 0));
        panelSuperior.add(titulo);
        add(panelSuperior, BorderLayout.NORTH);

        // --- PANEL IZQUIERDO ---
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBackground(Color.WHITE);
        panelIzquierdo.setPreferredSize(new Dimension(300, 0));
        
        try {
            URL url = getClass().getResource("/imagenes/logo_ITS.png");
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(250, 140, Image.SCALE_SMOOTH);
                panelIzquierdo.add(new JLabel(new ImageIcon(img)), BorderLayout.NORTH);
            }
        } catch (Exception e) {}

        JLabel lblInfo = new JLabel("<html><body style='padding: 20px;'>"
                + "<b>Control de Gestión:</b><br><br>"
                + "Seleccione un reporte para visualizar:<br>"
                + "• Listados de alumnos.<br>"
                + "• Ocupación en tiempo real.<br>"
                + "• Vencimientos de cuotas.<br>"
                + "• Rendimiento docente."
                + "</body></html>");
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelIzquierdo.add(lblInfo, BorderLayout.CENTER);
        add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL CENTRAL ---
        JPanel panelCentral = new JPanel(new GridLayout(6, 1, 10, 12));
        panelCentral.setBackground(colorFondo);
        panelCentral.setBorder(new EmptyBorder(25, 50, 25, 50));

        JButton btnInscriptos = crearBotonEstilizado("Listado de Inscriptos por Clase");
        JButton btnCupos = crearBotonEstilizado("Estado de Cupos Disponibles");
        JButton btnMembresia = crearBotonEstilizado("Socios con Membresía Vencida");
        JButton btnClasesProfesor = crearBotonEstilizado("Carga Horaria por Profesor");
        JButton btnTipoSocio = crearBotonEstilizado("Socios por Tipo de Categoría");
        JButton btnVolver = crearBotonEstilizado("Volver al Menú Principal");

        btnVolver.setForeground(new Color(0, 102, 204));

        btnInscriptos.addActionListener(e -> { 
            new ReportesInscriptosPorClase().setVisible(true); 
            this.dispose(); 
        });

        btnCupos.addActionListener(e -> { 
            new ReportesCuposDisponibles().setVisible(true); 
            this.dispose(); 
        });

        btnMembresia.addActionListener(e -> { 
            new ReportesMembresiaVencida().setVisible(true); 
            this.dispose(); 
        });
        
        btnClasesProfesor.addActionListener(e -> { 
            new ReportesClasesPorProfesor().setVisible(true); 
            this.dispose(); 
        });
        
        btnTipoSocio.addActionListener(e -> { 
            new ReportesSociosPorTipos().setVisible(true); 
            this.dispose(); 
        });

        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            this.dispose();
        });

        panelCentral.add(btnInscriptos);
        panelCentral.add(btnCupos);
        panelCentral.add(btnMembresia);
        panelCentral.add(btnClasesProfesor);
        panelCentral.add(btnTipoSocio);
        panelCentral.add(btnVolver);

        add(panelCentral, BorderLayout.CENTER);
    }

    private JButton crearBotonEstilizado(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14)); 
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 210, 210), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        return btn;
    }
}
