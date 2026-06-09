/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import dao.AuditoriaDAO;
import modelo.Auditoria;

/**
 *
 * @author bryan
 */
public class AuditoriaUtil {
    
    public static void registrar(String accion){

        Auditoria auditoria = new Auditoria();

        auditoria.setAccion(accion);
        auditoria.setUsuario(Sesion.getUsuarioActual());

        AuditoriaDAO dao = new AuditoriaDAO();

        dao.registrar(auditoria);
    }
    
}
