package gui;

import javax.swing.*;
import java.awt.*;

public class PanelManager {

    private FormularioProyecto formularioProyecto;
    private ReporteProyectos reporteProyectos;
    JFrame jFrame;

    public PanelManager() {
        formularioProyecto = null;
        reporteProyectos = null;

        jFrame = new JFrame("Bug Tracker - Sistema de Gestión");
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ¡CAMBIO ACÁ! Le decimos que arranque con el Menú Principal
        mostrarMenuPrincipal();
    }

    // Tu método original intacto
    public void mostrar(JPanel panel) {
        jFrame.getContentPane().removeAll();
        jFrame.getContentPane().add(BorderLayout.CENTER, panel);
        jFrame.getContentPane().validate();
        jFrame.getContentPane().repaint();
        jFrame.setVisible(true);
        jFrame.pack();
        jFrame.setLocationRelativeTo(null);
    }

    // Tu switch original intacto
    public void mostrar(int codigoPantalla) {
        switch (codigoPantalla) {
            case 1:
                formularioProyecto = (formularioProyecto == null) ? new FormularioProyecto(this) : formularioProyecto;
                mostrar(formularioProyecto);
                break;
            case 2:
                reporteProyectos = new ReporteProyectos(this);
                mostrar(reporteProyectos);
                break;
        }
    }


    public void mostrarMenuPrincipal() {
        mostrar(new MenuPrincipal(this));
    }

    public void mostrarMenuAdministrador() {
        mostrar(new MenuAdministrador(this));
    }

    // Métodos rápidos para que los botones de proyectos sigan funcionando bien
    public void mostrarFormularioProyecto() {
        mostrar(1);
    }

    public void mostrarReporteProyectos() {
        mostrar(2);
    }
    public void mostrarFormularioUsuario() {
        mostrar(new FormularioUsuario(this));
    }
    public void mostrarReporteUsuarios() {
        mostrar(new ReporteUsuarios(this));
    }
}