package repositories;

import dataBase.ConexionBD;
import models.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarVentasDB {
    public static boolean insertVenta(Venta venta) {
        Boolean respuesta;
        String insertVentaString = "INSERT INTO ventas VALUES (?,?,?,?,?)";
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        try (Connection con =conexionBD.connect()){
            pst = con.prepareStatement(insertVentaString);
            pst.setInt(1,venta.getIdVenta());
            pst.setInt(2,venta.getIdCoche());
            pst.setInt(3,venta.getIdCliente());
            pst.setDate(4,venta.getFechaVenta());
            pst.setDouble(5,venta.getPrecioFinal());
            pst.executeUpdate();
            respuesta = true;
        } catch (SQLException e) {
            respuesta = false;
        }
        return respuesta;
    }
}
