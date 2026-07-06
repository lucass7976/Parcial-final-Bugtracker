package gui;

import entidades.Usuario;
import service.ServiceUsuario;
import service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioUsuario extends JPanel {
    private ServiceUsuario serviceUsuario;
    private PanelManager panel;

    private int idBuscadoConfirmado = -1;

    private JLabel tituloLabel;
    private JPanel panelFormulario;
    private JPanel panelBotones;

    private JLabel jLabelId;
    private JTextField jTextFieldId;
    private JLabel jLabelNombre;
    private JTextField jTextFieldNombre;
    private JLabel jLabelPermisos;

    private JCheckBox chkReportar;
    private JCheckBox chkEstado;
    private JCheckBox chkTiempo;
    private JCheckBox chkCerrar;

    private JButton jButtonBuscar;
    private JButton jButtonGrabar;
    private JButton jButtonModificar;
    private JButton jButtonEliminar;
    private JButton jButtonVerUsuarios; // ¡El botón nuevo!
    private JButton jButtonVolver;

    public FormularioUsuario(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceUsuario = new ServiceUsuario();
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        tituloLabel = new JLabel("Asignación de Permisos a Usuarios", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(50, 50, 150));
        add(tituloLabel, BorderLayout.NORTH);

        panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(3, 2, 15, 20));

        Font fuenteEtiquetas = new Font("SansSerif", Font.BOLD, 14);
        Font fuenteCajas = new Font("SansSerif", Font.PLAIN, 14);

        jLabelId = new JLabel("ID de Usuario:");
        jLabelId.setFont(fuenteEtiquetas);
        jTextFieldId = new JTextField();
        jTextFieldId.setFont(fuenteCajas);

        jLabelNombre = new JLabel("Nombre del Empleado:");
        jLabelNombre.setFont(fuenteEtiquetas);
        jTextFieldNombre = new JTextField();
        jTextFieldNombre.setFont(fuenteCajas);

        jLabelPermisos = new JLabel("Permisos en Issues:");
        jLabelPermisos.setFont(fuenteEtiquetas);

        JPanel panelCheckboxes = new JPanel(new GridLayout(2, 2));
        chkReportar = new JCheckBox("Reportar Issue");
        chkEstado = new JCheckBox("Cambiar Estado");
        chkTiempo = new JCheckBox("Indicar Tiempo");
        chkCerrar = new JCheckBox("Cerrar Issue");

        panelCheckboxes.add(chkReportar);
        panelCheckboxes.add(chkEstado);
        panelCheckboxes.add(chkTiempo);
        panelCheckboxes.add(chkCerrar);

        panelFormulario.add(jLabelId);
        panelFormulario.add(jTextFieldId);
        panelFormulario.add(jLabelNombre);
        panelFormulario.add(jTextFieldNombre);
        panelFormulario.add(jLabelPermisos);
        panelFormulario.add(panelCheckboxes);

        add(panelFormulario, BorderLayout.CENTER);

        panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(2, 3, 10, 10));

        jButtonBuscar = crearBoton("Buscar por ID", new Color(241, 196, 15));
        jButtonGrabar = crearBoton("Grabar Nuevo", new Color(46, 204, 113));
        jButtonModificar = crearBoton("Modificar", new Color(230, 126, 34));
        jButtonEliminar = crearBoton("Eliminar", new Color(231, 76, 60));
        jButtonVerUsuarios = crearBoton("Ver Usuarios", new Color(52, 152, 219)); // Celeste como en proyectos
        jButtonVolver = crearBoton("Volver", new Color(41, 53, 64));

        panelBotones.add(jButtonBuscar);
        panelBotones.add(jButtonGrabar);
        panelBotones.add(jButtonModificar);
        panelBotones.add(jButtonEliminar);
        panelBotones.add(jButtonVolver);
        panelBotones.add(jButtonVerUsuarios); // Reemplazamos el de limpiar

        add(panelBotones, BorderLayout.SOUTH);

        // BUSCAR
        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(jTextFieldId.getText());
                    Usuario u = serviceUsuario.consultarUsuario(id);
                    if (u != null) {
                        jTextFieldNombre.setText(u.getNombre());

                        String permisosDB = u.getPerfil();
                        chkReportar.setSelected(permisosDB != null && permisosDB.contains("Reportar"));
                        chkEstado.setSelected(permisosDB != null && permisosDB.contains("Estado"));
                        chkTiempo.setSelected(permisosDB != null && permisosDB.contains("Tiempo"));
                        chkCerrar.setSelected(permisosDB != null && permisosDB.contains("Cerrar"));

                        idBuscadoConfirmado = id;
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró ningún usuario.", "Aviso", JOptionPane.WARNING_MESSAGE);
                        limpiarCajas();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese un ID válido.");
                } catch (ServiceException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        jButtonGrabar.addActionListener(e -> guardarOModificar(false));
        jButtonModificar.addActionListener(e -> guardarOModificar(true));

        // ELIMINAR
        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(jTextFieldId.getText());
                    if (id != idBuscadoConfirmado) {
                        JOptionPane.showMessageDialog(null, "Debe buscar el usuario primero.", "Denegado", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    int confirmacion = JOptionPane.showConfirmDialog(null, "¿Eliminar usuario " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        serviceUsuario.eliminarUsuario(id);
                        JOptionPane.showMessageDialog(null, "Usuario eliminado.");
                        limpiarCajas();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al eliminar.");
                }
            }
        });

        // NUEVO EVENTO: Ver Reporte de Usuarios
        jButtonVerUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrarReporteUsuarios();
            }
        });

        jButtonVolver.addActionListener(e -> panel.mostrarMenuAdministrador());
    }

    private void guardarOModificar(boolean esModificacion) {
        try {
            int id = Integer.parseInt(jTextFieldId.getText());
            String nombre = jTextFieldNombre.getText();

            StringBuilder permisosBuilder = new StringBuilder();
            if (chkReportar.isSelected()) permisosBuilder.append("Reportar, ");
            if (chkEstado.isSelected()) permisosBuilder.append("Estado, ");
            if (chkTiempo.isSelected()) permisosBuilder.append("Tiempo, ");
            if (chkCerrar.isSelected()) permisosBuilder.append("Cerrar, ");

            String permisos = permisosBuilder.toString();
            if (!permisos.isEmpty()) {
                permisos = permisos.substring(0, permisos.length() - 2);
            } else {
                permisos = "Sin Permisos";
            }

            Usuario u = new Usuario(id, nombre, permisos);

            if (esModificacion) {
                serviceUsuario.modificarUsuario(u);
                JOptionPane.showMessageDialog(null, "Modificado con éxito.");
            } else {
                serviceUsuario.agregarUsuario(u);
                JOptionPane.showMessageDialog(null, "Registrado con éxito.");
            }
            limpiarCajas();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al guardar. Verifique los datos.");
        }
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorFondo);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setFocusPainted(false);
        return boton;
    }

    private void limpiarCajas() {
        jTextFieldId.setText("");
        jTextFieldNombre.setText("");
        chkReportar.setSelected(false);
        chkEstado.setSelected(false);
        chkTiempo.setSelected(false);
        chkCerrar.setSelected(false);
        jTextFieldId.requestFocus();
        idBuscadoConfirmado = -1;
    }
}