package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JPanel {

    private PanelManager panelManager;

    public MenuPrincipal(PanelManager panelManager) {
        this.panelManager = panelManager;

        // 1 fila, 2 columnas: divide la pantalla al 50% de forma exacta
        this.setLayout(new GridLayout(1, 2, 20, 20));
        this.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Botón Izquierdo: Usuario Común (Azul)
        JButton btnUsuario = new JButton("USUARIO COMÚN");
        btnUsuario.setFont(new Font("Arial", Font.BOLD, 22));
        btnUsuario.setBackground(Color.BLUE);
        btnUsuario.setForeground(Color.WHITE);

        // Botón Derecho: Administrador (Rojo)
        JButton btnAdmin = new JButton("ADMINISTRADOR");
        btnAdmin.setFont(new Font("Arial", Font.BOLD, 22));
        btnAdmin.setBackground(Color.RED);
        btnAdmin.setForeground(Color.WHITE);

        this.add(btnUsuario);
        this.add(btnAdmin);

        // --- LÓGICA DE SEGURIDAD ---

        // 1. USUARIO COMÚN (Pide ID)
        btnUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String input = JOptionPane.showInputDialog(null, "Ingrese su ID de empleado:", "Acceso de Usuario", JOptionPane.QUESTION_MESSAGE);
                if (input != null && !input.trim().isEmpty()) {
                    // Por ahora, simulamos el paso (acá luego conectaremos el ServiceUsuario)
                    JOptionPane.showMessageDialog(null, "ID " + input + " detectado.\nPróximo paso: Ir a Incidencias.");
                }
            }
        });

        // 2. ADMINISTRADOR (Pide Contraseña Maestra con asteriscos)
        btnAdmin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPasswordField passwordField = new JPasswordField();
                Object[] mensaje = {"Ingrese la clave de Administrador:", passwordField};

                int opcion = JOptionPane.showConfirmDialog(null, mensaje, "Seguridad del Sistema", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (opcion == JOptionPane.OK_OPTION) {
                    String password = new String(passwordField.getPassword());

                    if (password.equals("admin123")) {
                        // ¡CAMBIO ACÁ! En vez de un cartel, abrimos la botonera real
                        panelManager.mostrarMenuAdministrador();
                    } else {
                        JOptionPane.showMessageDialog(null, "Contraseña incorrecta. Acceso denegado.", "Alerta de Seguridad", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }
}