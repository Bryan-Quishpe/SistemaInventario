package conexion;

/**
 *
 * @author bryan
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/techinventory";
    private static final String USER = "root";
    private static final String PASSWORD = "bryan280699";
    
    public static Connection getConexion(){
        Connection conexion = null;
        try{
            conexion = DriverManager.getConnection(URL,USER,PASSWORD);
            
            System.out.println("conexion exitosa");
        } 
        catch (SQLException e){
            System.out.println("error: "+e.getMessage());
        }
        
        return conexion;
    }
}
