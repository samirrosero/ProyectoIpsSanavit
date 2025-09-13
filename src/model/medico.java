package model;

public class medico {
    private int id_medico;
    private String nombre;
    private String especialidad;
    private int id_usuario;

    public medico(int id_medico, String nombre, String especialidad, int id_usuario){
        this.id_medico= id_medico;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.id_usuario= id_usuario;
    }
    public int getIdMedico(){
        return id_medico;
    }
    
    public void setIdMedico(int id_medico){
        this.id_medico= id_medico;
    }
    public String getNombre(){
        return nombre;
    }
    
    @Override
    public String toString() {
        return this.nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getEspecialidad (){
        return especialidad;
    }
    public void setEspecialidad (String especialidad){
        this.especialidad= especialidad;
    }
    public int getIdUsuario(){
        return id_usuario;
    }
    public void setIdUsuario( int id_usuario){
        this.id_usuario= id_usuario;
    }
}
