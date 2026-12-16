package pe.edu.isil;

import java.util.Scanner;
import pe.edu.isil.repositorio.RepositorioProductosMemoria;
import pe.edu.isil.servicio.ServicioProductos;
import pe.edu.isil.ui.MenuProductos;

public class MainProductos {
    public static void main(String[] args) {
        ServicioProductos servicio = new ServicioProductos(new RepositorioProductosMemoria());
        new MenuProductos(new Scanner(System.in), servicio).mostrar();
    }
}
