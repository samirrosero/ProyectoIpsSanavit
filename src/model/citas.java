package model;
import java.sql.Date;
import java.sql.Time;

public class citas {
    private int id_cita;
    private int id_medico;
    private Date fecha_cita;
    private Time hora_cita;
    private String modalidad;
    private int id_paciente;

    public citas(int id_cita,int id_medico, Date fecha_cita, Time hora_cita, String modalidad, int id_paciente) {
        this.id_cita = id_cita;
        this.id_medico = id_medico;
        this.fecha_cita = fecha_cita;
        this.hora_cita = hora_cita;
        this.modalidad = modalidad;
        this.id_paciente = id_paciente;

    }

    public int getIdCita() {
        return id_cita;
    }

    public void setIdCita(int id_cita) {
        this.id_cita = id_cita;
    }
    public int getIdMedico() {
        return id_medico;
    }

    public void setIdMedico(int id_medico) {
        this.id_medico = id_medico;
    }
    public Date getFecha() {
        return fecha_cita;
    }

    public void setFecha(Date fecha_cita) {
        this.fecha_cita = fecha_cita;
    }

    public Time getHora() {
        return hora_cita;
    }

    public void setHora(Time hora_cita) {
        this.hora_cita = hora_cita;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
        public int getIdPaciente(){
        return id_paciente;
    }
    public void setIdPaciente(int id_paciente){
        this.id_paciente= id_paciente;
    }
}

