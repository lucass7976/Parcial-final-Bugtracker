package gui;

import entidades.Usuario;
import service.ServiceException;
import service.ServiceUsuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ReporteUsuarios extends JPanel {
    private PanelManager panelManager;
    private JLabel tituloReporte;
    private JTable jTable;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;
    private JButton btnVolver;
    private ServiceUsuario serviceUsuario;

    public ReporteUsuarios(PanelManager panelManager) {
        this.panelManager = panelManager;
        this.serviceUsuario = new ServiceUsuario();
        armarTablaReporte();
    }

    public void armarTablaReporte() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        tituloReporte = new JLabel("Listado General de Empleados y Permisos", SwingConstants.CENTER);
        tituloReporte.setFont(new Font("Arial", Font.BOLD, 22));
        tituloReporte.setForeground(new Color(50, 50, 150));
        add(tituloReporte, BorderLayout.NORTH);

        contenido = new DefaultTableModel();
        contenido.addColumn("ID de Usuario");
        contenido.addColumn("Nombre del Empleado");
        contenido.addColumn("Permisos Asignados");

        try {
            ArrayList<Usuario> usuarios = serviceUsuario.buscarTodos();
            for (Usuario u : usuarios) {
                Object[] fila = new Object[3];
                fila[0] = u.getId();
                fila[1] = u.getNombre();
                fila[2] = u.getPerfil(); // Acá están guardados los permisos textuales
                contenido.addRow(fila);
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar reporte: " + e.getMessage());
        }

        jTable = new JTable(contenido);
        jTable.setRowHeight(30);
        jTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        jTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        // Ajustamos los anchos para que se lean bien los permisos
        jTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        jTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        jTable.getColumnModel().getColumn(2).setPreferredWidth(300);

        scrollPane = new JScrollPane();
        scrollPane.setViewportView(jTable);
        add(scrollPane, BorderLayout.CENTER);

        btnVolver = new JButton("<- Volver a Gestión de Usuarios");
        btnVolver.setBackground(Color.DARK_GRAY);
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel panelSur = new JPanel();
        panelSur.add(btnVolver);
        add(panelSur, BorderLayout.SOUTH);

        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Regresamos al formulario de usuarios
                panelManager.mostrarFormularioUsuario();
            }
        });
    }
}
