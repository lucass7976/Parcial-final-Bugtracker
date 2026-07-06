package dao;

import entidades.Usuario;
import entidades.UserManager;
import java.sql.*;
import java.util.ArrayList;

public class DaoUsuario implements IDAO<Usuario> {
    private String DB_JDBC_DRIVER = "org.h2.Driver";
    // Asegurate de que esta URL sea la misma que tenías antes
    private String DB_URL = "jdbc:h2:file:C:\\Users\\luky1\\OneDrive\\Desktop\\2Proyecto laboratorio 1\\miBase";
    private String DB_USER = "lucas";
    private String DB_PASSWORD = "";

    @Override
    public void agregar(Usuario elemento) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("INSERT INTO Usuario VALUES(?,?,?)");
            ps.setInt(1, elemento.getId());
            ps.setString(2, elemento.getNombre());
            ps.setString(3, elemento.getPerfil());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new DaoException("Error al agregar usuario");
        }
    }

    @Override
    public void modificar(Usuario elemento) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("UPDATE Usuario SET nombre=?, perfil=? WHERE id=?");
            ps.setString(1, elemento.getNombre());
            ps.setString(2, elemento.getPerfil());
            ps.setInt(3, elemento.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new DaoException("Error al modificar usuario");
        }
    }

    @Override
    public void eliminar(int id) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("DELETE FROM Usuario WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new DaoException("Error al eliminar usuario");
        }
    }

    @Override
    public Usuario consultar(int id) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM Usuario WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String nombre = rs.getString("nombre");
                String perfil = rs.getString("perfil");
                return new Usuario(id, nombre, perfil);
            }
        } catch (Exception e) {
            throw new DaoException("Error al consultar usuario");
        }
        return null;
    }

    @Override
    public ArrayList<Usuario> consultarTodos() throws DaoException {
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM Usuario");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String perfil = rs.getString("perfil");
                listaUsuarios.add(new Usuario(id, nombre, perfil));
            }
        } catch (Exception e) {
            throw new DaoException("Error al consultar la lista de usuarios");
        }
        return listaUsuarios;
    }
}