package model;

public class usuario {
  private int id_usuario;
    private int id_rol;
    private String nombre_usuario;
    private String contraseña;
    private String nombreRol;

    public usuario( int id_usuario, int id_rol, String nombre_usuario, String contraseña, String nombreRol){
        this.id_usuario= id_usuario;
        this.id_rol= id_rol;
        this.nombre_usuario= nombre_usuario;
        this.contraseña= contraseña;
        this.nombreRol = nombreRol;
    }
        //metodos get y set de cada atributo 
        public int getIdUsuario(){
            return id_usuario;
        }   
        public void setIdUsuario( int id_usuario){
                this.id_usuario = id_usuario;
            }
        
                public int getIdRol (){
                return id_rol;
            }
            public void setIdRol( int id_rol){
                this.id_rol = id_rol;

            }    public String getNombre_Usuario(){
                return nombre_usuario;
            }            
            
            public void setNombre_Usuario( String nombre_usuario){
                this.nombre_usuario= nombre_usuario;
            }
                public String getContraseña (){
                return contraseña;
            }
            public void setContraseña( String contraseña){
                this.contraseña= contraseña;
            }
            public String getNombreRol() {
                return nombreRol;
            }
            public void setNombreRol(String nombreRol) {
                this.nombreRol = nombreRol;
            }


}