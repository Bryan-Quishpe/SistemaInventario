/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;

/**
 *
 * @author bryan
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import modelo.Auditoria;



public class AuditoriaDAO {

    public boolean registrar(Auditoria auditoria) {

        String sql = "INSERT INTO auditoria (accion, fecha, idUsuario) VALUES (?, NOW(), ?)";

        try (Connection con = ConexionBD.getConexion(); 
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, auditoria.getAccion());
//            ps.setString(2, auditoria.getModulo());
//            ps.setString(3, auditoria.getDescripcion());
            ps.setInt(2,auditoria.getUsuario().getIdUsuario());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
