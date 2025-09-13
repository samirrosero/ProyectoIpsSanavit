package model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
public class PacienteDAO {
    private PreparedStatement pst;
    private ResultSet rs;
    public boolean  insertarPaciente(paciente paciente){
        boolean state = false;
        String sql = "INSERT INTO paciente (nombre, correo,edad, telefono, sexo, direccion, identificacion, id_usuario) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionPool.getInstance().getConnection();
             PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, paciente.getNombre());
            pst.setString(2, paciente.getCorreo());
            pst.setInt(3,paciente.getEdad());
            pst.setString(4, paciente.getTelefono());
            pst.setString(5, paciente.getSexo());
            pst.setString(6, paciente.getDireccion());
            pst.setString(7, paciente.getIdentificacion());
            pst.setInt(8, paciente.getIdUsuario());

            int res = pst.executeUpdate();
            if (res > 0) {
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        paciente.setIdPaciente(rs.getInt(1));
                    }
                }
                state = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return state;
    }
    public ArrayList<paciente>selectPacientes(String filter, ArrayList<String>data){
        ArrayList<paciente> list = new ArrayList<>();
        paciente paciente;
        Connection connect= null;
    
    try {
        connect = ConnectionPool.getInstance().getConnection();
        if(connect != null){
            String sql ="";
            switch (filter) {
                case "nombre":
                    sql= "SELECT * FROM paciente WHERE nombre REGEXP ?";
                    pst = connect.prepareStatement(sql);
                    pst.setString(1, data.get(0));
                    break;
                case "identificacion":
                sql= "SELECT * FROM paciente WHERE identificacion=? ";
                pst.setInt(1, Integer.parseInt(data.get(0)));
                default:
                sql= "SELECT * FROM paciente WHERE 1";
                pst= connect.prepareStatement(sql);
                    break;
            }
            rs= pst.executeQuery();
            while (rs.next()){
                paciente = new paciente(0, sql, sql, 0, sql, sql, filter, sql,0);
                paciente.setIdPaciente(rs.getInt("id_paciente"));
                paciente.setNombre(rs.getString("nombre"));
                paciente.setCorreo(rs.getString("correo"));
                paciente.setEdad(rs.getInt("edad"));;
                paciente.setTelefono(rs.getString("telefono"));
                paciente.setSexo(rs.getString("sexo"));
                paciente.setDireccion(rs.getString("direccion"));
                paciente.setIdentificacion(rs.getString("identificacion"));
                paciente.setIdUsuario(rs.getInt("id_usuario"));

                list.add(paciente);
            }
        }else{    
            System.out.println("Conexion fallida");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    } finally{
        try {
            ConnectionPool.getInstance().closeConnection(connect);
        } catch (Exception e) {
             System.out.println(e.getMessage()); 
        }
    }

        return list;
    }
    public boolean updatePaciente(paciente paciente){

        boolean state = false;
        Connection connect = null;

        try{

            connect = ConnectionPool.getInstance().getConnection();

            if(connect != null){

                String sql = "UPDATE paciente SET identificacion=?, nombre=?, correo=?, edad=?, telefono=?,sexo=?, direccion=? WHERE id_paciente=?";

                pst = connect.prepareStatement(sql);
                pst.setString(1, paciente.getIdentificacion());
                pst.setString(2,paciente.getNombre());
                pst.setString(3,paciente.getCorreo());
                pst.setInt(4, paciente.getEdad());
                pst.setString(5,paciente.getTelefono());
                pst.setString(6, paciente.getSexo());
                pst.setString(7, paciente.getDireccion());
                pst.setInt(8, paciente.getIdPaciente());

                int res = pst.executeUpdate();

                state = res > 0;

            }else{
                System.out.println("Conexión Fallida");
            }


        }catch(Exception ex){

            System.out.println(ex.getMessage());
        
        }finally{
            try {
                ConnectionPool.getInstance().closeConnection(connect);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }


        return state;


    }
    public boolean deletePaciente(int id_paciente){

        boolean state = false;
        Connection connect = null;

        try{

            connect = ConnectionPool.getInstance().getConnection();

            if(connect != null){

                String sql = "DELETE FROM paciente WHERE id_paciente=?";

                pst = connect.prepareStatement(sql);
                pst.setInt(1, id_paciente);

                int res = pst.executeUpdate();

                state = res > 0;

            }else{
                System.out.println("Conexión Fallida");
            }


        }catch(Exception ex){

            System.out.println(ex.getMessage());
        
        }finally{
            try {
                ConnectionPool.getInstance().closeConnection(connect);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }


        return state;


    }
    //obtenerPacientepor ID
    public paciente obtenerPacientePorIdUsuario(int id_usuario) {
      paciente paciente = null;
    String sql = "SELECT * FROM paciente WHERE id_usuario = ?";
    
    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
         
        stmt.setInt(1, id_usuario);
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            paciente = new paciente(id_usuario, sql, sql, id_usuario, sql, sql, sql, sql, id_usuario);
            paciente.setIdPaciente(rs.getInt("id_paciente"));
            paciente.setNombre(rs.getString("nombre"));
            paciente.setCorreo(rs.getString("correo"));
            paciente.setEdad(rs.getInt("edad"));
            paciente.setTelefono(rs.getString("telefono"));
            paciente.setSexo(rs.getString("sexo"));
            paciente.setDireccion(rs.getString("direccion"));
            paciente.setIdentificacion(rs.getString("identificacion"));
            paciente.setIdUsuario(rs.getInt("id_usuario")); 
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return paciente;
}
        public paciente obtenerPacientePorId(int id_paciente) {
    paciente paciente = null;

    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement("SELECT * FROM paciente WHERE id_paciente = ?")) {

        stmt.setInt(1, id_paciente);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            paciente = new paciente(id_paciente, null, null, id_paciente, null, null, null, null, id_paciente);
            paciente.setIdPaciente(rs.getInt("id_paciente"));
            paciente.setNombre(rs.getString("nombre"));
            paciente.setCorreo(rs.getString("correo"));
            paciente.setEdad(rs.getInt("edad"));
            paciente.setTelefono(rs.getString("telefono"));
            paciente.setSexo(rs.getString("sexo"));
            paciente.setDireccion(rs.getString("direccion"));
            paciente.setIdentificacion(rs.getString("identificacion"));
            
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return paciente;
}

}

