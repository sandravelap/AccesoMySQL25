package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.IO.println;

public class ConexionBD {
    //definimos como constantes los datos de la conexión a la base de datos
    private static final String URL = "jdbc:mysql://localhost:3606/pruebaBD?yearIsDateType=false";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";

    public static Connection connect(){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            println("Conexión OK");
        } catch (SQLException e) {
            println("Conexión mal");
        }
        return conexion;
    }
}
