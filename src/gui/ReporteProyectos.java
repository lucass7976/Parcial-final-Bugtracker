package gui;

import service.ServiceProyecto;
import service.ServiceException;
import entidades.Proyecto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ReporteProyectos extends JPanel {
    private PanelManager panelManager;
    private JLabel tituloReporte;
    private JTable jTable;
    private JButton volver;
    private DefaultTableModel contenido;
    private JScrollPane scrollPane;

    public ReporteProyectos(PanelManager panelManager) {
        this.panelManager = panelManager;
        armarTablaReporte();
    }

    public void armarTablaReporte() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título limpio
        tituloReporte = new JLabel("Reporte General de Proyectos", SwingConstants.CENTER);
        tituloReporte.setFont(new Font("Arial", Font.BOLD, 22));
        tituloReporte.setForeground(new Color(50, 50, 150));
        add(tituloReporte, BorderLayout.NORTH);

        contenido = new DefaultTableModel();
        contenido.addColumn("ID del Proyecto");
        contenido.addColumn("Nombre Asignado");

        jTable = new JTable(contenido);

        jTable.setRowHeight(30);
        jTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        jTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        jTable.getTableHeader().setBackground(new Color(230, 230, 230));

        scrollPane = new JScrollPane();

        scrollPane.setViewportView(jTable);
        add(scrollPane, BorderLayout.CENTER);

        // Botón limpio
        volver = new JButton("Volver al Formulario");
        volver.setFont(new Font("Arial", Font.BOLD, 14));
        volver.setBackground(new Color(100, 100, 100));
        volver.setForeground(Color.WHITE);
        volver.setFocusPainted(false);
        add(volver, BorderLayout.SOUTH);

        volver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelManager.mostrar(1);
            }
        });

        ServiceProyecto service = new ServiceProyecto();
        try {

            ArrayList<Proyecto> proyectos = service.buscarTodos();
            for (Proyecto p : proyectos) {
                Object[] fila = new Object[2];
                fila[0] = p.getId();
                fila[1] = p.getNombre();
                contenido.addRow(fila);
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar la tabla: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
