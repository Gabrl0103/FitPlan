package com.fitplan.service;

import com.fitplan.model.RegistroProgreso;
import com.fitplan.repository.ProgressRepository;

import java.time.LocalDate;
import java.util.List;

public class ProgressService {

    private final ProgressRepository progressRepository;

    public ProgressService() {
        this.progressRepository = new ProgressRepository();
    }

    public String registrarMedicion(String usuarioId, double peso, String notas) {
        if (peso < 30 || peso > 300) {
            throw new IllegalArgumentException("Peso invalido. Rango: 30-300 kg.");
        }
        RegistroProgreso registro = new RegistroProgreso(
                null, usuarioId, LocalDate.now(), peso, notas);
        return progressRepository.insertar(registro);
    }

    public List<RegistroProgreso> obtenerHistorial(String usuarioId) {
        return progressRepository.buscarPorUsuario(usuarioId);
    }

    public List<RegistroProgreso> obtenerUltimosRegistros(String usuarioId, int cantidad) {
        return progressRepository.buscarUltimos(usuarioId, cantidad);
    }
}
