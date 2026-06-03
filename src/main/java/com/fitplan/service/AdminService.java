package com.fitplan.service;

import com.fitplan.model.Usuario;
import com.fitplan.repository.UsuarioRepository;

import java.util.List;

public class AdminService {

    private final UsuarioRepository usuarioRepository;

    public AdminService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.listarTodos();
    }

    public boolean activarUsuario(String usuarioId) {
        return usuarioRepository.actualizarEstado(usuarioId, true);
    }

    public boolean desactivarUsuario(String usuarioId) {
        return usuarioRepository.actualizarEstado(usuarioId, false);
    }
}
