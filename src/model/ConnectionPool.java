package model;
import java.sql.Connection;
import java.sql.SQLException;
import org.apache.commons.dbcp2.BasicDataSource;

public class ConnectionPool { // es un conjunto limitado de conexiones a una base de datos, dichas conexiones puede
    // ser reutilizadas por los diferentes usuarios
  private final String DB="historia_clinica_sanavit";
    private final String URL="jdbc:mysql://localhost:3306/"+DB;
    private final String USER="root";
    private final String PASS="1234567890";
    
    private static ConnectionPool dataSource; //unico objeto, de acesso privado y estatico
    private BasicDataSource basicDataSource=null; // nos permite hacer una conexion pool
    
    private ConnectionPool(){ // metodo constructor y privado para en otras clases no iniciarla
     
        basicDataSource = new BasicDataSource();
        basicDataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        basicDataSource.setUsername(USER);
        basicDataSource.setPassword(PASS);
        basicDataSource.setUrl(URL);
        
        basicDataSource.setMinIdle(5); // minimo de conexiones inactivas que pueden haber
        basicDataSource.setMaxIdle(10);// maximo de conexiones activas que pueden haber
        basicDataSource.setMaxTotal(15);// total de conexiones e inactivas pueden tener
        basicDataSource.setMaxWaitMillis(-1);// tiempo de espera de conexiones en caso de que no hayan mas conexiones
        
    }
    
    public static ConnectionPool getInstance() { //inicializar una instancia de esa clase
        if (dataSource == null) {
        
            dataSource = new ConnectionPool();
            return dataSource;
        } else {
            return dataSource;
        }
    }

    public Connection getConnection() throws SQLException{
        return this.basicDataSource.getConnection();
    } // para establecer la conexion, 
    
    public void closeConnection(Connection connection) throws SQLException {
        connection.close();
    }    
    
    public static void main(String[] args) {
        
    }
}
