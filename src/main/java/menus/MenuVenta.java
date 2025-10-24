package menus;

import services.ClientesServices;
import services.CochesServices;
import services.VentasServices;

import java.nio.file.Path;
import java.util.Scanner;

import static java.lang.IO.println;
import static libs.UserData.pedirRuta;
import static libs.Leer.pedirCadena;

public class MenuVenta {
    private boolean salir = false;
    private Scanner sc = new Scanner(System.in);
    private CochesServices cochesServices = new CochesServices();
    private ClientesServices clientesServices = new ClientesServices();
    private VentasServices ventasServices = new VentasServices();

    public void muestraMenu() {
        String opcion;
        do {
            System.out.println("Introduce los datos del cliente o 0 para salir:");
            System.out.println("1. Introduce el nombre del cliente.");
            System.out.println("2. Introduce el modelo del coche vendido.");
            System.out.println("3. Introduce el precio final del coche.");
            System.out.println("4. Hacer la inserción.");
            System.out.println("0. Salir");
            opcion = this.pideOpcion();
            this.procesaOpcion(opcion);
        } while (!salir);
    }

    private String pideOpcion() {
        return this.sc.nextLine();
    }

    private void procesaOpcion(String opcion) {
        switch (opcion) {
            case "0" -> salir = true;
            case "1" -> {
                String nombreCliente = pedirCadena ("Introduce el nombre: ");
                Integer idCliente = clientesServices.clienteByName(nombreCliente);
                if ( idCliente== 0) {
                    System.out.println("El nombre del cliente no existe");
                }else{
                    System.out.println("Cliente ok con id: " + idCliente);
                };
            }
            case "2" -> {
                Path p = pedirRuta("Introduce la ruta del archivo csv:");
                println(clientesServices.insertarClienteService(p));
            }
            case "3" -> {
                Path p = pedirRuta("Introduce la ruta del archivo csv:");
                println(ventasServices.insertarVentaService(p));
            }
            default -> System.out.println("Opción incorrecta");
        }
    }
}
