package service;

import dao.DaoUsuario;
import dao.DaoException;
import entidades.Usuario;
import java.util.ArrayList;

public class ServiceUsuario {
    private DaoUsuario daoUsuario;

    public ServiceUsuario() {
        daoUsuario = new DaoUsuario();
    }

    public void agregarUsuario(Usuario usuario) throws ServiceException {
        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
            throw new ServiceException("Error: El nombre no puede estar vacío.");
        }
        try {
            daoUsuario.agregar(usuario);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void modificarUsuario(Usuario usuario) throws ServiceException {
        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
            throw new ServiceException("Error: El nombre no puede estar vacío.");
        }
        try {
            daoUsuario.modificar(usuario);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void eliminarUsuario(int id) throws ServiceException {
        try {
            daoUsuario.eliminar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public Usuario consultarUsuario(int id) throws ServiceException {
        try {
            return daoUsuario.consultar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public ArrayList<Usuario> buscarTodos() throws ServiceException {
        try {
            return daoUsuario.consultarTodos();
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }
}