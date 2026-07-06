package gui;

import entidades.Proyecto;
import service.ServiceProyecto;
import service.ServiceException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormularioProyecto extends JPanel {
    ServiceProyecto serviceProyecto;
    PanelManager panel;

    // Memoria interna para saber qué buscó el usuario
    private int idBuscadoConfirmado = -1;

    // Componentes visuales
    JLabel tituloLabel;
    JPanel panelFormulario;
    JPanel panelBotones;
    JLabel jLabelId;
    JTextField jTextFieldId;
    JLabel jLabelNombre;
    JTextField jTextFieldNombre;

    // botones
    JButton jButtonBuscar;
    JButton jButtonGrabar;
    JButton jButtonModificar;
    JButton jButtonEliminar;
    JButton jButtonReporte;
    JButton jButtonVolver;

    public FormularioProyecto(PanelManager panel) {
        this.panel = panel;
        armarFormulario();
    }

    public void armarFormulario() {
        serviceProyecto = new ServiceProyecto();
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // --- TÍTULO ---
        tituloLabel = new JLabel("Gestión de Proyectos", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(50, 50, 150));
        add(tituloLabel, BorderLayout.NORTH);

        // --- FORMULARIO ---
        panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(2, 2, 15, 25)); // 2 filas, 2 columnas

        Font fuenteEtiquetas = new Font("SansSerif", Font.BOLD, 14);
        Font fuenteCajas = new Font("SansSerif", Font.PLAIN, 14);

        jLabelId = new JLabel("ID del Proyecto:");
        jLabelId.setFont(fuenteEtiquetas);
        jTextFieldId = new JTextField();
        jTextFieldId.setFont(fuenteCajas);

        jLabelNombre = new JLabel("Nombre del Proyecto:");
        jLabelNombre.setFont(fuenteEtiquetas);
        jTextFieldNombre = new JTextField();
        jTextFieldNombre.setFont(fuenteCajas);

        panelFormulario.add(jLabelId);
        panelFormulario.add(jTextFieldId);
        panelFormulario.add(jLabelNombre);
        panelFormulario.add(jTextFieldNombre);
        add(panelFormulario, BorderLayout.CENTER);

        // --- PANEL DE BOTONES ---
        panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(2, 3, 10, 10)); // Cuadrícula para botones

        jButtonBuscar = crearBoton("Buscar por ID", new Color(241, 196, 15));
        jButtonGrabar = crearBoton("Grabar Nuevo", new Color(46, 204, 113));
        jButtonModificar = crearBoton("Modificar", new Color(230, 126, 34));
        jButtonEliminar = crearBoton("Eliminar", new Color(231, 76, 60));
        jButtonReporte = crearBoton("Ver Reporte", new Color(52, 152, 219));
        jButtonVolver = crearBoton("volver", new Color(41, 53, 64));

        panelBotones.add(jButtonBuscar);
        panelBotones.add(jButtonGrabar);
        panelBotones.add(jButtonModificar);
        panelBotones.add(jButtonEliminar);
        panelBotones.add(jButtonVolver);
        panelBotones.add(jButtonReporte);

        add(panelBotones, BorderLayout.SOUTH);


        // ACCIÓN: BUSCAR
        jButtonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(jTextFieldId.getText());
                    Proyecto p = serviceProyecto.consultarProyecto(id);
                    if (p != null) {
                        jTextFieldNombre.setText(p.getNombre());

                        // ¡NUEVO! Guardamos el ID en la memoria porque lo encontró
                        idBuscadoConfirmado = id;

                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró ningún proyecto con el ID " + id, "Aviso", JOptionPane.WARNING_MESSAGE);
                        jTextFieldNombre.setText("");

                        // ¡NUEVO! Reseteamos la memoria porque no encontró nada
                        idBuscadoConfirmado = -1;
                    }
                } catch (NumberFormatException ex) {
                    // Acá atrapamos si pone letras en vez de números
                    JOptionPane.showMessageDialog(null, "Ingrese un ID numérico válido para buscar.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (ServiceException ex) {
                    // Acá atrapamos los errores de la base de datos
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ACCIÓN: GRABAR
        jButtonGrabar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(jTextFieldId.getText());
                    String nombre = jTextFieldNombre.getText();
                    serviceProyecto.agregarProyecto(new Proyecto(id, nombre));
                    JOptionPane.showMessageDialog(null, "Proyecto guardado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    limpiarCajas();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "El ID debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, s.getMessage(), "Error en Base de Datos", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // ACCIÓN: MODIFICAR
        jButtonModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(jTextFieldId.getText());
                    String nombre = jTextFieldNombre.getText();
                    serviceProyecto.modificarProyecto(new Proyecto(id, nombre));
                    JOptionPane.showMessageDialog(null, "Proyecto modificado con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    limpiarCajas();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "El ID debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, s.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ACCIÓN: ELIMINAR
        jButtonEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               try {
                   int id = Integer.parseInt(jTextFieldId.getText());

        // ¡NUEVO! Validamos que haya buscado este ID antes
                    if (id != idBuscadoConfirmado) {
                      JOptionPane.showMessageDialog(null, "ERROR: Debe buscar el proyecto primero antes de poder eliminarlo.", "Acción denegada", JOptionPane.WARNING_MESSAGE);
                      return; // Cortamos la ejecución acá, no avanza al cartel de confirmación
                   }

                   int confirmacion = JOptionPane.showConfirmDialog(null, "¿Está seguro que desea eliminar el proyecto " + id + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        serviceProyecto.eliminarProyecto(id);
                        JOptionPane.showMessageDialog(null, "Proyecto eliminado", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                        limpiarCajas();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese el ID del proyecto a eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (ServiceException s) {
                    JOptionPane.showMessageDialog(null, s.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ACCIÓN: VER REPORTE
        jButtonReporte.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrar(2);
            }
        });

        // ACCIÓN: VOLVER
        jButtonVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.mostrarMenuAdministrador();
            }
        });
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
        jTextFieldId.requestFocus();

        idBuscadoConfirmado = -1;
    }
}