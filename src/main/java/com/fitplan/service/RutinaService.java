package com.fitplan.service;

import com.fitplan.model.Ejercicio;
import com.fitplan.model.ObjetivoFisico;
import com.fitplan.model.Rutina;
import com.fitplan.repository.EjercicioRepository;
import com.fitplan.repository.RutinaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RutinaService {

    private static final int MAX_EJERCICIOS_POR_RUTINA = 6;

    private final RutinaRepository rutinaRepository;
    private final EjercicioRepository ejercicioRepository;

    public RutinaService() {
        this.rutinaRepository   = new RutinaRepository();
        this.ejercicioRepository = new EjercicioRepository();
    }

    public Rutina generarRutina(String usuarioId, ObjetivoFisico objetivo) {
        List<Ejercicio> disponibles = ejercicioRepository.buscarPorObjetivo(objetivo);
        Collections.shuffle(disponibles);
        List<Ejercicio> seleccionados = disponibles.subList(
                0, Math.min(MAX_EJERCICIOS_POR_RUTINA, disponibles.size()));

        String nombre = "Rutina " + objetivo.getDescripcion() + " - " + LocalDate.now();
        Rutina rutina = new Rutina(null, usuarioId, nombre, objetivo, LocalDate.now(), false);

        List<String> ids = seleccionados.stream()
                .map(Ejercicio::getId)
                .collect(Collectors.toList());

        String rutinaId = rutinaRepository.insertar(rutina, ids);
        rutina.setId(rutinaId);
        seleccionados.forEach(rutina::agregarEjercicio);
        return rutina;
    }

    public List<Rutina> obtenerHistorial(String usuarioId) {
        List<Rutina> rutinas = rutinaRepository.buscarPorUsuario(usuarioId);
        for (Rutina r : rutinas) {
            List<String> ids = rutinaRepository.obtenerEjercicioIds(r.getId());
            List<Ejercicio> ejercicios = ejercicioRepository.buscarPorIds(ids);
            r.setEjercicios(ejercicios);
        }
        return rutinas;
    }

    public boolean marcarCompletada(String rutinaId) {
        return rutinaRepository.marcarComoCompletada(rutinaId);
    }

    public long obtenerTotalCompletadas(String usuarioId) {
        return rutinaRepository.contarCompletadasPorUsuario(usuarioId);
    }
}
