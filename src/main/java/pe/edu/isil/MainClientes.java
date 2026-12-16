
package pe.edu.isil;

import java.util.Scanner;

import pe.edu.isil.repositorio.RepositorioClientesMemoria;
import pe.edu.isil.servicio.ServicioClientes;
import pe.edu.isil.ui.MenuClientes;

public class MainClientes {

    public static void main(String[] args) {

        RepositorioClientesMemoria repositorio =
                new RepositorioClientesMemoria();

        ServicioClientes servicio =
                new ServicioClientes(repositorio);

        Scanner entrada = new Scanner(System.in);

        MenuClientes menu = new MenuClientes(entrada, servicio);

        menu.mostrar();
    }
}
