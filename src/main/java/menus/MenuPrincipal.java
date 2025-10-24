package menus;

import services.ClientesServices;
import services.CochesServices;
import services.VentasServices;

import java.nio.file.Path;
import java.util.Scanner;

import static java.lang.IO.println;
import static libs.UserData.pedirRuta;
import static libs.UserData.pedirRutaJson;

public class MenuPrincipal {
    private boolean salir = false;
    private Scanner sc = new Scanner(System.in);
    private CochesServices cochesServices = new CochesServices();
    private ClientesServices clientesServices = new ClientesServices();
    private VentasServices ventasServices = new VentasServices();

    public void muestraMenu() {
        String opcion;
        do {
            System.out.println("Elige una opcion:");
            System.out.println("1. Leer coches desde csv.");
            System.out.println("2. Leer clientes desde csv");
            System.out.println("3. Leer ventas desde csv");
            System.out.println("4. Insertar nueva venta");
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
                Path p = pedirRuta("Introduce la ruta del archivo csv");
                println(cochesServices.insertarCocheService(p));
            }
            case "2" -> {
                Path p = pedirRuta("Introduce la ruta del archivo csv:");
                println(clientesServices.insertarClienteService(p));
            }
            case "3" -> {
                Path p = pedirRuta("Introduce la ruta del archivo csv:");
                println(ventasServices.insertarVentaService(p));
            }
            case "4" -> {
                MenuVenta menuVenta = new MenuVenta();
                menuVenta.muestraMenu();
            }
            default -> System.out.println("Opción incorrecta");
        }
    }
}