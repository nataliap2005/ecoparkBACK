
package com.ecopark.dao;

import com.ecopark.conexion.ConexionBD;
import com.ecopark.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public void insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, email, contrasena, celular, discapacidad, metodo_pago) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getCelular());
            ps.setBoolean(5, usuario.isDiscapacidad());
            ps.setString(6, usuario.getMetodoPago());

            ps.executeUpdate();
            System.out.println("Usuario insertado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
        }
    }

    public void consultarUsuarios() {
        String sql = "SELECT id_usuario, nombre, email, contrasena, celular, discapacidad, metodo_pago FROM usuario";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("===== LISTA DE USUARIOS =====");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id_usuario")
                    + " | Nombre: " + rs.getString("nombre")
                    + " | Email: " + rs.getString("email")
                    + " | Contraseña: " + rs.getString("contrasena")
                    + " | Celular: " + rs.getString("celular")
                    + " | Discapacidad: " + rs.getBoolean("discapacidad")
                    + " | Método de pago: " + rs.getString("metodo_pago")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios: " + e.getMessage());
        }
    }

    public void consultarUsuarioPorId(int idUsuario) {
        String sql = "SELECT id_usuario, nombre, email, contrasena, celular, discapacidad, metodo_pago FROM usuario WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("===== USUARIO ENCONTRADO =====");
                    System.out.println(
                        "ID: " + rs.getInt("id_usuario")
                        + " | Nombre: " + rs.getString("nombre")
                        + " | Email: " + rs.getString("email")
                        + " | Contraseña: " + rs.getString("contrasena")
                        + " | Celular: " + rs.getString("celular")
                        + " | Discapacidad: " + rs.getBoolean("discapacidad")
                        + " | Método de pago: " + rs.getString("metodo_pago")
                    );
                } else {
                    System.out.println("No se encontró un usuario con ese ID.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuario por ID: " + e.getMessage());
        }
    }

    public void actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre = ?, email = ?, contrasena = ?, celular = ?, discapacidad = ?, metodo_pago = ? WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getCelular());
            ps.setBoolean(5, usuario.isDiscapacidad());
            ps.setString(6, usuario.getMetodoPago());
            ps.setInt(7, usuario.getIdUsuario());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario actualizado correctamente.");
            } else {
                System.out.println("No se encontró el usuario para actualizar.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
        }
    }

    public void eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario eliminado correctamente.");
            } else {
                System.out.println("No se encontró el usuario para eliminar.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }
    }
}