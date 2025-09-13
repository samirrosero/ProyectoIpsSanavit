package model;
import java.util.Map;
import java.util.HashMap;
import java.sql.Connection;
import java.sql.PreparedStatement;//se usa para ejecutar sentencias SQL precompiladas en una base de datos
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; // ejecutar instrucciones
// DAO permite abstraer las interacciones  entre una aplicacion y una base de datos.
public class UsuarioDAO {
public usuario autenticarUsuario(String nombre_usuario, String contraseña) {
    usuario u = null;
    String sql = 
        "SELECT u.id_usuario, u.id_rol, u.nombre_usuario, u.contraseña, r.nombre_rol AS nombreRol " +
        "FROM usuario u " +
        "JOIN rol r ON u.id_rol = r.id_rol " +
        "WHERE u.nombre_usuario = ? AND u.contraseña = ?";
    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setString(1, nombre_usuario);
        stmt.setString(2, contraseña);
        
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                u = new usuario(
                    rs.getInt("id_usuario"),
                    rs.getInt("id_rol"),
                    rs.getString("nombre_usuario"),
                    rs.getString("contraseña"),
                    rs.getString("nombreRol")
                );
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return u;
}

public int insertarUsuario(usuario u) throws SQLException {
    int idGenerado = -1;
    String sql = "INSERT INTO usuario (id_rol, nombre_usuario, contraseña) VALUES (?, ?, ?)";

    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setInt(1, u.getIdRol());
        stmt.setString(2, u.getNombre_Usuario());
        stmt.setString(3, u.getContraseña());

        int filasAfectadas = stmt.executeUpdate();

        if (filasAfectadas > 0) {
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    idGenerado = generatedKeys.getInt(1);
                }
            }
        }
    }

    return idGenerado;
}


    public usuario obtenerUsuario(String nombre, String contrasena) {
        String sql = "SELECT * FROM usuario WHERE nombre_usuario = ? AND contraseña = ?";
        try (Connection conexion = ConnectionPool.getInstance().getConnection();
             PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, contrasena);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                usuario u = new usuario(0, 0, nombre, contrasena, nombre);
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setNombre_Usuario(rs.getString("nombre_usuario"));
                u.setContraseña(rs.getString("contraseña"));
                u.setIdRol(rs.getInt("id_rol"));
                return u;
            }

        } catch (SQLException e) {
            System.err.println("ERROR al obtener usuario:");
            e.printStackTrace();
        }

        return null;
    }
public int obtenerIdRolPorNombre(String nombreRol) {
    int idRol = -1;

    String sql = "SELECT id_rol FROM rol WHERE LOWER(nombre_rol) = ?";

    try (Connection conexion = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conexion.prepareStatement(sql)) {

        stmt.setString(1, nombreRol.toLowerCase());
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            idRol = rs.getInt("id_rol");
        }

    } catch (SQLException e) {
        System.out.println("Error al obtener ID del rol: " + e.getMessage());
    }

    return idRol;
}

    //añadido
    public Map<String, Integer> obtenerRoles() throws SQLException {
    Map<String, Integer> roles = new HashMap<>();
    String sql = "SELECT id_rol, nombre_rol FROM rol";

    try (Connection conn = ConnectionPool.getInstance().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            int idRol = rs.getInt("id_rol");
            String nombreRol = rs.getString("nombre_rol");
            roles.put(nombreRol, idRol);
        }
    }
    return roles;
}
}


         
