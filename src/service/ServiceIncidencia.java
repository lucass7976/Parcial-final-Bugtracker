package service;

import dao.DaoIncidencia;
import dao.DaoException;
import entidades.Incidencia;
import java.util.ArrayList;

public class ServiceIncidencia {
    private DaoIncidencia daoIncidencia;

    public ServiceIncidencia() {
        daoIncidencia = new DaoIncidencia();
    }

    public void agregarIncidencia(Incidencia incidencia) throws ServiceException {
        if (incidencia.getHorasEstimadas() < 0 || incidencia.getHorasInvertidas() < 0) {
            throw new ServiceException("Error: Las horas no pueden ser negativas.");
        }
        try {
            daoIncidencia.agregar(incidencia);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void modificarIncidencia(Incidencia incidencia) throws ServiceException {
        if (incidencia.getHorasEstimadas() < 0 || incidencia.getHorasInvertidas() < 0) {
            throw new ServiceException("Error: Las horas no pueden ser negativas.");
        }
        try {
            daoIncidencia.modificar(incidencia);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void eliminarIncidencia(int id) throws ServiceException {
        try {
            daoIncidencia.eliminar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public Incidencia consultarIncidencia(int id) throws ServiceException {
        try {
            return daoIncidencia.consultar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public ArrayList<Incidencia> obtenerIncidenciasDeProyecto(int idProyecto) {
        return daoIncidencia.consultarPorProyecto(idProyecto);
    }
}
