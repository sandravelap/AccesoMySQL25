import dataBase.ConexionSGBD;
import dataBase.EstructuraDB;
import menus.MenuPrincipal;

public class MySQLApp {
    static void main() {
        /*EstructuraDB estructuraDB = new EstructuraDB();
        //estructuraDB.createDB("pruebaBD");
        estructuraDB.createTableCoches();
        estructuraDB.createTablaClientes();
        estructuraDB.createTableVentas();*/
        MenuPrincipal menuPrincipal = new MenuPrincipal();
        menuPrincipal.muestraMenu();
    }
}
