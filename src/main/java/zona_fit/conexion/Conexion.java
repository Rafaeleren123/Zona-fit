package zona_fit.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String BASEDATO = "zona_fit_db";
    private static final String URL = "jdbc:mysql://localhost:3306/"+BASEDATO;
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "root";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL,USUARIO,CONTRASENA);
    }
}
