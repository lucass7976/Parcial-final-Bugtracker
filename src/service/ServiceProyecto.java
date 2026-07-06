package service;

import dao.DaoProyecto;
import dao.DaoException;
import entidades.Proyecto;

import java.util.ArrayList;

public class ServiceProyecto {
    private DaoProyecto daoProyecto;

    public ServiceProyecto() {

        daoProyecto = new DaoProyecto();
    }

    public void agregarProyecto(Proyecto proyecto) throws ServiceException {
        // verificar que el nombre no esté vacío.
        if (proyecto.getNombre() == null || proyecto.getNombre().trim().isEmpty()) {
            throw new ServiceException("ERROR: El nombre del proyecto no puede estar vacío");
        }

        try {
            daoProyecto.agregar(proyecto);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public Proyecto consultarProyecto(int id) throws ServiceException {
        try {
            return daoProyecto.consultar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void modificarProyecto(Proyecto proyecto) throws ServiceException {
        try {
            daoProyecto.modificar(proyecto);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void eliminarProyecto(int id) throws ServiceException {
        try {
            daoProyecto.eliminar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public ArrayList<Proyecto> buscarTodos() throws ServiceException {
        try {
            return daoProyecto.consultarTodos();
        } catch (Exception e) {
            throw new ServiceException("Error al buscar los proyectos");
        }
    }

}

