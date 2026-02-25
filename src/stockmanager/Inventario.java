package stockmanager;

import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        System.out.println("✔ Producto agregado: " + p.getNombre());
    }

    public void listarTodos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }
        System.out.println("=== INVENTARIO ===");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void eliminarProducto(int id) {
        Producto aEliminar = null;
        for (Producto p : productos) {
            if (p.getId() == id) {
                aEliminar = p;
                break;
            }
        }
        if (aEliminar != null) {
            productos.remove(aEliminar);
            System.out.println("✔ Producto eliminado: " + aEliminar.getNombre());
        } else {
            System.out.println("✘ No se encontró producto con id: " + id);
        }
    }
}
