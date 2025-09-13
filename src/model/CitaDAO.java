package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public boolean agendarCita(citas citas) {
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean estado = false;
        
        try {
            conn = ConnectionPool.getInstance().getConnection();
            String sql = "INSERT INTO cita (fecha_cita, hora_cita, modalidad, id_medico, id_paciente) VALUES (?, ?, ?, ?, ?)"; // id_cita es autoincremental
            stmt = conn.prepareStatement(sql);
            stmt.setDate(1, citas.getFecha());
            stmt.setTime(2, citas.getHora());
            stmt.setString(3, citas.getModalidad());
            stmt.setInt(4, citas.getIdMedico());
            stmt.setInt(5, citas.getIdPaciente());

            estado = stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }

        return estado;
    }
    public List<citas> obtenerCitasPorMedico(int id_medico) {
    List<citas> lista = new ArrayList<>();

    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(
             "SELECT * FROM cita WHERE id_medico = ?")) {

        stmt.setInt(1, id_medico);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            citas cita = new citas(
                rs.getInt("id_cita"),
                rs.getInt("id_paciente"),
                rs.getDate("fecha_cita"),
                rs.getTime("hora_cita"),
                rs.getString("modalidad"),
                rs.getInt("id_medico")
            );
            lista.add(cita);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}

}

