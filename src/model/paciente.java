package model;
public class paciente {
    private int id_paciente;
    private String nombre;
    private String correo;
    private int edad;
    private String telefono;
    private String sexo;
    private String direccion;
    private String identificacion;
    private int id_usuario;

    public paciente(int id_paciente, String nombre, String correo,int edad, String telefono, String sexo,
                    String direccion, String identificacion, int id_usuario) {
        this.id_paciente = id_paciente;
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        this.telefono = telefono;
        this.sexo = sexo;
        this.direccion = direccion;
        this.identificacion = identificacion;
        this.id_usuario = id_usuario;
    }

    public int getIdPaciente() { 
        return id_paciente; }

    public void setIdPaciente(int id_paciente) { 
        this.id_paciente = id_paciente; }
        
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    public int getIdUsuario(){
        return id_usuario;
    }
    public void setIdUsuario(int id_usuario){
        this.id_usuario= id_usuario;
    }
}
