package com.fitplan.service;

import com.fitplan.model.ObjetivoFisico;
import com.fitplan.model.PerfilFisico;
import com.fitplan.repository.PerfilRepository;

import java.util.Optional;

public class UsuarioService {

    private final PerfilRepository perfilRepository;

    public UsuarioService() {
        this.perfilRepository = new PerfilRepository();
    }

    public String guardarPerfil(String usuarioId, double peso, double altura,
                                int edad, String genero, ObjetivoFisico objetivo) {
        if (peso < 30 || peso > 300 || altura < 100 || altura > 250 ||
            edad < 10 || edad > 100) {
            throw new IllegalArgumentException("Datos de perfil fuera de rango.");
        }
        Optional<PerfilFisico> existente = perfilRepository.buscarPorUsuarioId(usuarioId);
        String id = existente.map(PerfilFisico::getId).orElse(null);
        PerfilFisico perfil = new PerfilFisico(id, usuarioId, peso, altura, edad, genero, objetivo);
        return perfilRepository.guardar(perfil);
    }

    public Optional<PerfilFisico> obtenerPerfil(String usuarioId) {
        return perfilRepository.buscarPorUsuarioId(usuarioId);
    }
}
