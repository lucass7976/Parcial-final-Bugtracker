package dao;

import entidades.Proyecto;

import java.sql.*;
import java.util.ArrayList;

public class DaoProyecto implements IDAO<Proyecto> {
    private String DB_JDBC_DRIVER = "org.h2.Driver";
    private String DB_URL = "jdbc:h2:file:C:\\Users\\luky1\\OneDrive\\Desktop\\2Proyecto laboratorio 1\\miBase";
    private String DB_USER = "lucas";
    private String DB_PASSWORD = "";

    @Override
    public void agregar(Proyecto elemento) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            System.out.println("driver cargado");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("se conecto");

            preparedStatement = connection.prepareStatement("INSERT INTO Proyecto VALUES(?,?)");
            preparedStatement.setInt(1, elemento.getId());
            preparedStatement.setString(2, elemento.getNombre());

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new DaoException("Error al agregar el proyecto");
        }
    }

    @Override
    public void eliminar(int id) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            System.out.println("driver cargado");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("se conecto");

            preparedStatement = connection.prepareStatement("DELETE FROM Proyecto WHERE id=?");
            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al eliminar el proyecto");
        }
    }

    @Override
    public void modificar(Proyecto elemento) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            System.out.println("driver cargado");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("se conecto");

            preparedStatement = connection.prepareStatement("UPDATE Proyecto SET nombre=? WHERE id=?");
            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setInt(2, elemento.getId());

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al modificar el proyecto");
        }
    }

    @Override
    public Proyecto consultar(int id) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        Proyecto proyecto = null;

        try {
            Class.forName(DB_JDBC_DRIVER);
            System.out.println("driver cargado");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("se conecto");

            preparedStatement = connection.prepareStatement("SELECT * FROM Proyecto WHERE id=?");
            preparedStatement.setInt(1, id);

            ResultSet rs = preparedStatement.executeQuery();

            if (rs.next()) {
                String nombre = rs.getString("nombre");
                proyecto = new Proyecto(id, nombre);
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al consultar el proyecto");
        }
        return proyecto;
    }

    @Override
    public ArrayList<Proyecto> consultarTodos() {
        ArrayList<Proyecto> proyectos = new ArrayList<>();
        try {
            Class.forName(DB_JDBC_DRIVER);
            Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM Proyecto");
            ResultSet rs = preparedStatement.executeQuery();//devuleve el conjunto de resultados del h2

            //Mientras haya una fila más para leer:
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                proyectos.add(new Proyecto(id, nombre));
            }//recorre fila por fila, agarrá el ID y el Nombre. y armá un objeto Proyecto
            connection.close();
        } catch (Exception e) {
            System.out.println("Error al consultar todos: " + e.getMessage());
        }
        return proyectos;
    }
}
