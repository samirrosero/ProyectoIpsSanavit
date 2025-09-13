package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class HistoriaClinicaDAO {

    public boolean agregarHistoria(historia_clinica historia) {
        boolean resultado = false;

        try (Connection conn = ConnectionPool.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "INSERT INTO historia_clinica (id_paciente, id_cita, motivo_consulta, enfermedad_actual, antecedentes, diagnostico, tratamiento) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?)", PreparedStatement.RETURN_GENERATED_KEYS)) { // id_historia_clinica es autoincremental

            stmt.setInt(1, historia.getIdPaciente());
            stmt.setInt(2, historia.getIdCita());
            stmt.setString(3, historia.getMotivoConsulta());
            stmt.setString(4, historia.getEnfermedadActual());
            stmt.setString(5, historia.getAntecedentes());
            stmt.setString(6, historia.getDiagnostico());
            stmt.setString(7, historia.getTratamiento());

            int res = stmt.executeUpdate();
            if (res > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        historia.setIdHistoriaClinica(rs.getInt(1));
                    }
                }
                resultado = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return resultado;
    }

    public List<historia_clinica> obtenerHistoriasPorPaciente(int idPaciente) {
        List<historia_clinica> lista = new ArrayList<>();

        try (Connection conn = ConnectionPool.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT * FROM historia_clinica WHERE id_paciente = ?")) {

            stmt.setInt(1, idPaciente);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                historia_clinica h = new historia_clinica(idPaciente, idPaciente, idPaciente, null, null, null, null, null);
                h.setIdHistoriaClinica(rs.getInt("id_historia_clinica"));
                h.setIdPaciente(rs.getInt("id_paciente"));
                h.setIdCita(rs.getInt("id_cita"));
                h.setMotivoConsulta(rs.getString("motivo_consulta"));
                h.setEnfermedadActual(rs.getString("enfermedad_actual"));
                h.setAntecedentes(rs.getString("antecedentes"));
                h.setDiagnostico(rs.getString("diagnostico"));
                h.setTratamiento(rs.getString("tratamiento"));
                lista.add(h);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}

