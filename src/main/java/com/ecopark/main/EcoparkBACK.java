package com.ecopark.main;

import com.ecopark.dao.UsuarioDAO;
import com.ecopark.modelo.Usuario;

public class EcoparkBACK {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        Usuario nuevoUsuario = new Usuario(
                "Natalia Paredes",
                "natalia@gmail.com",
                "123456",
                "3001234567",
                false,
                "tarjeta"
        );

        usuarioDAO.insertarUsuario(nuevoUsuario);
        usuarioDAO.consultarUsuarios();

        Usuario usuarioActualizado = new Usuario(
                1,
                "Natalia Paredes Cambindo",
                "nataliap@gmail.com",
                "654321",
                "3110000000",
                true,
                "nequi"
        );

        usuarioDAO.actualizarUsuario(usuarioActualizado);
        usuarioDAO.consultarUsuarioPorId(1);

        usuarioDAO.eliminarUsuario(1);
        usuarioDAO.consultarUsuarios();
    }
}