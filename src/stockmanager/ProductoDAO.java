package stockmanager;

import java.sql.*;
import java.util.ArrayList;

public class ProductoDAO {

    public void insertar(Producto p) {
        String sql = "INSERT INTO productos (nombre, precio, stock, categoria_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNombre());
            stmt.setDouble(2, p.getPrecio());
            stmt.setInt(3, p.getStock());
            stmt.setInt(4, p.getCategoria().getId());
            stmt.executeUpdate();
            System.out.println("✔ Producto guardado en base de datos: " + p.getNombre());
        } catch (SQLException e) {
            System.out.println("✘ Error al insertar: " + e.getMessage());
        }
    }

    public ArrayList<Producto> listarTodos() {
        ArrayList<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, p.precio, p.stock, c.id as cat_id, c.nombre as cat_nombre, c.descripcion " +
                "FROM productos p JOIN categorias c ON p.categoria_id = c.id";
        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Categoria cat = new Categoria(rs.getInt("cat_id"), rs.getString("cat_nombre"), rs.getString("descripcion"));
                Producto p = new Producto(rs.getInt("id"), rs.getString("nombre"), rs.getDouble("precio"), rs.getInt("stock"), cat);
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("✘ Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("✔ Producto eliminado de base de datos, id: " + id);
        } catch (SQLException e) {
            System.out.println("✘ Error al eliminar: " + e.getMessage());
        }
    }
}
