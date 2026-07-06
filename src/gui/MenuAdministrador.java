package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuAdministrador extends JPanel {

    private PanelManager panelManager;

    public MenuAdministrador(PanelManager panelManager) {
        this.panelManager = panelManager;

        // 6 filas apiladas (1 columna) con separación de 15 píxeles entre sí
        this.setLayout(new GridLayout(6, 1, 15, 15));
        this.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Título del Panel
        JLabel lblTitulo = new JLabel("PANEL DE CONTROL - ADMINISTRADOR", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(150, 0, 0)); // Texto color rojo oscuro descriptivo

        // Creación de Botones
        JButton btnProyectos = new JButton("1. Gestión de Proyectos");
        JButton btnUsuarios = new JButton("2. Gestión de Usuarios");
        JButton btnIncidencias = new JButton("3. Gestión de Incidencias (Issues)");
        JButton btnReportes = new JButton("4. Ver Tabla Completa de Proyectos");
        JButton btnVolver = new JButton("<- Volver al Menú Principal");

        // Aplicamos colores intuitivos a los botones (RBG standard)
        btnProyectos.setBackground(new Color(173, 216, 230)); // Azul claro
        btnUsuarios.setBackground(new Color(255, 222, 173));  // Naranja/Crema suave
        btnIncidencias.setBackground(new Color(240, 128, 128)); // Rojo/Rosa suave
        btnReportes.setBackground(new Color(144, 238, 144));   // Verde claro
        btnVolver.setBackground(Color.LIGHT_GRAY);

        // Agregamos los componentes al panel en orden
        this.add(lblTitulo);
        this.add(btnProyectos);
        this.add(btnUsuarios);
        this.add(btnIncidencias);
        this.add(btnReportes);
        this.add(btnVolver);

        // --- ACCIONES DE LOS BOTONES ---

        btnProyectos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrarFormularioProyecto();
            }
        });

        btnUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrarFormularioUsuario();
            }
        });

        btnIncidencias.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "¡Botón Incidencias conectado! Próximo paso: Crear formulario de Incidencias.");
                // Aquí irá: panelManager.mostrarFormularioIncidencia();
            }
        });

        btnReportes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrarReporteProyectos(); // Llama a la tabla de reportes del parcial
            }
        });

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrarMenuPrincipal(); // Regresa a los dos botones gigantes
            }
        });


    }
}