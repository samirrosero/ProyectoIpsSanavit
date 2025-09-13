package testdbconnectionpool;

    import java.sql.Connection;
    import java.sql.SQLException;
    import model.ConnectionPool;

    public class TestDBConnectionPool {
        public static void main(String[] args) {
            
            try {

                Connection c =  ConnectionPool.getInstance().getConnection();
                if(c!=null){
                    System.out.println("conectado ");
                    ConnectionPool.getInstance().closeConnection(c);
                }else{
                    System.out.println("No conectado");                
                }

            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }   
    }
