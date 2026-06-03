package com.fitplan.service;

import com.fitplan.model.Usuario;
import com.fitplan.repository.UsuarioRepository;
import com.fitplan.util.PasswordUtil;

import java.util.Optional;

public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public AuthService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public Usuario login(String correo, String contrasena) {
        if (correo == null || correo.isEmpty() || contrasena == null || contrasena.isEmpty()) {
            return null;
        }
        Optional<Usuario> usuario = usuarioRepository.buscarPorCorreo(correo);
        if (usuario.isPresent() && usuario.get().isActivo()) {
            if (PasswordUtil.verificar(contrasena, usuario.get().getContrasena())) {
                return usuario.get();
            }
        }
        return null;
    }

    public String registrar(String nombre, String correo, String contrasena) {
        if (nombre == null || nombre.isEmpty() ||
            correo == null || correo.isEmpty() ||
            contrasena == null || contrasena.length() < 8) {
            return null;
        }
        if (usuarioRepository.correoExiste(correo)) {
            return null;
        }
        String hash = PasswordUtil.hashPassword(contrasena);
        return usuarioRepository.insertar(nombre, correo, hash, "usuario");
    }
}
