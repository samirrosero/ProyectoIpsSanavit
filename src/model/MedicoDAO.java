package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public boolean insertarMedico(medico medico) {
        boolean state = false;
        String sql = "INSERT INTO medico (nombre, especialidad, id_usuario) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionPool.getInstance().getConnection();
             PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, medico.getNombre());
            pst.setString(2, medico.getEspecialidad());
            pst.setInt(3, medico.getIdUsuario());

            int res = pst.executeUpdate();
            if (res > 0) {
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        medico.setIdMedico(rs.getInt(1));
                    }
                }
                state = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return state;
    }

    public ArrayList<medico> selectMedico(String filter, ArrayList<String> data) {
        ArrayList<medico> list = new ArrayList<>();
        medico medico;
        Connection connect = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            connect = ConnectionPool.getInstance().getConnection();
            if (connect != null) {
                String sql = "";
                switch (filter) {
                    case "nombre":
                        sql = "SELECT * FROM medico WHERE nombre REGEXP ?";
                        pst = connect.prepareStatement(sql);
                        pst.setString(1, data.get(0));
                        break;
                    case "identificacion":
                        sql = "SELECT * FROM medico WHERE especialidad = ?";
                        pst = connect.prepareStatement(sql);
                        pst.setString(1, data.get(0));
                        break;
                    default:
                        sql = "SELECT * FROM medico WHERE 1";
                        pst = connect.prepareStatement(sql);
                        break;
                }

                rs = pst.executeQuery();
                while (rs.next()) {
                    medico = new medico(0, filter, sql, 0);
                    medico.setIdMedico(rs.getInt("id_medico"));
                    medico.setNombre(rs.getString("nombre"));
                    medico.setEspecialidad(rs.getString("especialidad"));
                    medico.setIdUsuario(rs.getInt("id_usuario"));
                    list.add(medico);
                }
            } else {
                System.out.println("Conexion fallida");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (connect != null) ConnectionPool.getInstance().closeConnection(connect);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return list;
    }

    public boolean updateMedico(medico medico) {
        boolean state = false;
        Connection connect = null;
        PreparedStatement pst = null;

        try {
            connect = ConnectionPool.getInstance().getConnection();

            if (connect != null) {
                String sql = "UPDATE medico SET nombre = ?, especialidad = ? WHERE id_medico = ?";
                pst = connect.prepareStatement(sql);
                pst.setString(1, medico.getNombre());
                pst.setString(2, medico.getEspecialidad());
                pst.setInt(3, medico.getIdMedico());

                int res = pst.executeUpdate();
                state = res > 0;
            } else {
                System.out.println("Conexión Fallida");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connect != null) ConnectionPool.getInstance().closeConnection(connect);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return state;
    }

    public boolean deleteMedico(int id_medico) {
        boolean state = false;
        Connection connect = null;
        PreparedStatement pst = null;

        try {
            connect = ConnectionPool.getInstance().getConnection();

            if (connect != null) {
                String sql = "DELETE FROM medico WHERE id_medico = ?";
                pst = connect.prepareStatement(sql);
                pst.setInt(1, id_medico);

                int res = pst.executeUpdate();
                state = res > 0;
            } else {
                System.out.println("Conexión Fallida");
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (connect != null) ConnectionPool.getInstance().closeConnection(connect);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return state;
    }
    //AÑADIDO
    public medico obtenerMedicoPorIdUsuario(int id_usuario) {
      medico medico = null;
    String sql = "SELECT * FROM medico WHERE id_usuario = ?";
    
    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
         
        stmt.setInt(1, id_usuario);
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            medico = new medico(id_usuario, sql, sql, id_usuario);
            medico.setIdMedico(rs.getInt("id_medico"));
            medico.setIdUsuario(rs.getInt("id_usuario"));
            medico.setNombre(rs.getString("nombre"));
            medico.setEspecialidad(rs.getString("especialidad")); 
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return medico;
}
public List<String> obtenerEspecialidadesUnicas() {
    List<String> especialidades = new ArrayList<>();
    String sql = "SELECT DISTINCT especialidad FROM medico";

    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            especialidades.add(rs.getString("especialidad"));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return especialidades;
}
public List<medico> obtenerMedicosPorEspecialidad(String especialidad) {
    List<medico> medicos = new ArrayList<>();
    String sql = "SELECT * FROM medico WHERE especialidad = ?";

    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, especialidad);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            medico m = new medico(0, sql, especialidad, 0);
            m.setIdMedico(rs.getInt("id_medico"));
            m.setNombre(rs.getString("nombre"));
            m.setEspecialidad(rs.getString("especialidad"));
            medicos.add(m);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return medicos;
}

}  


