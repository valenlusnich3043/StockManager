package stockmanager;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Primero insertamos una categoria directo en Workbench no hace falta por codigo
        Categoria c1 = new Categoria(1, "Alimentos", "Productos alimenticios");

        ProductoDAO dao = new ProductoDAO();

        // Insertamos productos
        dao.insertar(new Producto(0, "Arroz", 150.0, 100, c1));
        dao.insertar(new Producto(0, "Aceite", 850.0, 50, c1));

        // Listamos desde la base de datos
        System.out.println("\n=== PRODUCTOS EN BASE DE DATOS ===");
        ArrayList<Producto> productos = dao.listarTodos();
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}
