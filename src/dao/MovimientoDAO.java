/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author bryan
 */
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.MovimientoInventario;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import modelo.Producto;
import modelo.Usuario;

public class MovimientoDAO {

    public boolean registrarMovimiento(MovimientoInventario movimiento) {
        ProductoDAO productoDAO = new ProductoDAO();

        int idProducto = movimiento.getProducto().getIdProducto();
        int stockActual = productoDAO.obtenerStock(idProducto);
        int nuevoStock = stockActual;

        if (movimiento.getTipoMovimiento().equals("ENTRADA")) {
            nuevoStock = stockActual + movimiento.getCantidad();
        } else {
            if (movimiento.getCantidad() > stockActual) {
                return false;
            }
            nuevoStock = stockActual - movimiento.getCantidad();
        }
        if (!productoDAO.actualizarStock(idProducto, nuevoStock)) {
            return false;
        }
        String sql = "INSERT INTO movimientosInventario (tipoMovimiento, cantidad, fecha, idProducto, idUsuario) VALUES (?, ?, NOW(), ?, ?)";

        try (Connection con = ConexionBD.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, movimiento.getTipoMovimiento());
            ps.setInt(2, movimiento.getCantidad());
            ps.setInt(3, movimiento.getProducto().getIdProducto());
            ps.setInt(4, movimiento.getUsuario().getIdUsuario());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<MovimientoInventario> listar() {
        List<MovimientoInventario> lista = new ArrayList<>();

        String sql = "SELECT m.*, p.nombre as Producto, u.usuario as Usuario FROM movimientosinventario m INNER JOIN productos p ON m.idProducto = p.idProducto INNER JOIN usuarios u ON m.idUsuario = u.idUsuario";

        try (Connection con = ConexionBD.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Producto producto = new Producto();
                producto.setIdProducto(rs.getInt("idProducto"));
                producto.setNombre(rs.getString("Producto"));

                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("idUsuario"));
                usuario.setUsuario(rs.getString("Usuario"));

                MovimientoInventario movimiento = new MovimientoInventario();
                movimiento.setIdMovimiento(rs.getInt("idMovimiento"));
                movimiento.setTipoMovimiento((rs.getString("tipoMovimiento")));
                movimiento.setCantidad(rs.getInt("cantidad"));
                movimiento.setFecha(rs.getDate("fecha"));
                movimiento.setProducto(producto);
                movimiento.setUsuario(usuario);

                lista.add(movimiento);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public int contarMovimientos() {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM movimientosInventario";

        try (Connection con = ConexionBD.getConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    public Map<String, Integer> obtenerMovimientosPorTipo() {
        Map<String, Integer> datos = new HashMap<>();

        String sql = "SELECT tipoMovimiento, COUNT(*) total FROM movimientosInventario GROUP BY tipoMovimiento";

        try (Connection con = ConexionBD.getConexion(); 
                PreparedStatement ps = con.prepareStatement(sql); 
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                datos.put(rs.getString("tipoMovimiento"),rs.getInt("total"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return datos;
    }
}
