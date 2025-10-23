package dataBase;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static java.lang.IO.println;

public class EstructuraDB {
    public static void createDB(String nameDB){
        ConexionSGBD connectionSGBD = new ConexionSGBD();
        try (Connection conSGBD = connectionSGBD.connect()) {
            //crear un objeto para pasarle consultas al SGBD
            Statement crearBD = conSGBD.createStatement();
            crearBD.executeUpdate("CREATE DATABASE IF NOT EXISTS "+nameDB);
        } catch (SQLException e) {
            println("la sentencia no está bien");
        }
    }
    public static void createTableCoches(){
        ConexionBD connectionBD = new ConexionBD();
        String tablaCochesString = "CREATE TABLE IF NOT EXISTS coches (\n" +
                "    id_coche INT AUTO_INCREMENT PRIMARY KEY,\n" +
                "    marca VARCHAR(50) NOT NULL,\n" +
                "    modelo VARCHAR(50) NOT NULL,\n" +
                "    año YEAR NOT NULL,\n" +
                "    bastidor VARCHAR(17) UNIQUE NOT NULL, -- Cambiado de 'vin' a 'bastidor'\n" +
                "    precio DECIMAL(10, 2) NOT NULL,\n" +
                "    disponible BOOLEAN NOT NULL DEFAULT TRUE\n" +
                ")";
        try(Connection conBD = connectionBD.connect()){
            Statement crearTabla = conBD.createStatement();
            crearTabla.executeUpdate(tablaCochesString);
        }catch(SQLException e){
            println("Sentencia SQL incorrecta");
        }
    }

    public static void createTablaClientes(){
        ConexionBD connectionBD = new ConexionBD();
        String tablaClientesString ="CREATE TABLE IF NOT EXISTS clientes (\n" +
                "    id_cliente INT AUTO_INCREMENT PRIMARY KEY,\n" +
                "    nombre VARCHAR(100) NOT NULL,\n" +
                "    telefono VARCHAR(20),\n" +
                "    email VARCHAR(100) UNIQUE\n" +
                ")";
        try(Connection conBD = connectionBD.connect()){
            Statement crearTabla = conBD.createStatement();
            crearTabla.executeUpdate(tablaClientesString);
        }catch(SQLException e){
            println("Sentencia SQL incorrecta");
        }
    }

    public static void createTableVentas(){
        ConexionBD connectionBD = new ConexionBD();
        String tablaVentasString ="CREATE TABLE IF NOT EXISTS ventas (\n" +
                "    id_venta INT AUTO_INCREMENT PRIMARY KEY,\n" +
                "    id_coche INT UNIQUE NOT NULL,\n" +
                "    id_cliente INT NOT NULL,\n" +
                "    fecha_venta DATE NOT NULL,\n" +
                "    precio_final DECIMAL(10, 2) NOT NULL,\n" +
                "    \n" +
                "    -- Definición de Claves Foráneas\n" +
                "    FOREIGN KEY (id_coche) REFERENCES coches(id_coche),\n" +
                "    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente)\n" +
                ")";
        try(Connection conBD = connectionBD.connect()){
            Statement crearTabla = conBD.createStatement();
            crearTabla.executeUpdate(tablaVentasString);
        }catch(SQLException e){
            println("Sentencia SQL incorrecta");
        }
    }
}
