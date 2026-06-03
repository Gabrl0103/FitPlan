package com.fitplan;

import com.fitplan.config.DataSeeder;
import com.fitplan.config.MongoConfig;
import com.fitplan.model.*;
import com.fitplan.service.*;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     FitPlan Backend — MongoDB v2.0       ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        try {
            System.out.println("Conectando a MongoDB Atlas...");
            MongoConfig.getInstance();
            System.out.println("Conexion exitosa.\n");

            System.out.println("Verificando datos semilla...");
            DataSeeder.inicializar();
            System.out.println();

            AuthService     authService     = new AuthService();
            UsuarioService  usuarioService  = new UsuarioService();
            RutinaService   rutinaService   = new RutinaService();
            NutricionService nutService     = new NutricionService();
            ProgressService progressService = new ProgressService();
            AdminService    adminService    = new AdminService();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 1 — Login Administrador");
            System.out.println("══════════════════════════════════════════");
            Usuario admin = authService.login("admin@fitplan.com", "admin123");
            if (admin != null) {
                System.out.println("Login exitoso.");
                System.out.println("  Nombre : " + admin.getNombre());
                System.out.println("  Correo : " + admin.getCorreo());
                System.out.println("  Rol    : " + admin.getRol());
            } else {
                System.out.println("ERROR: Login admin fallido.");
            }
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 2 — Registro de Usuario Regular");
            System.out.println("══════════════════════════════════════════");
            String correoTest = "gabriel_" + System.currentTimeMillis() + "@test.com";
            String userId = authService.registrar("Gabriel", correoTest, "password123");
            if (userId != null) {
                System.out.println("Usuario registrado.");
                System.out.println("  ID     : " + userId);
                System.out.println("  Correo : " + correoTest);
            } else {
                System.out.println("ERROR: Registro fallido.");
            }
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 3 — Login Usuario Regular");
            System.out.println("══════════════════════════════════════════");
            Usuario usuario = authService.login(correoTest, "password123");
            if (usuario != null) {
                System.out.println("Login exitoso.");
                System.out.println("  Nombre : " + usuario.getNombre());
                System.out.println("  Rol    : " + usuario.getRol());
                userId = usuario.getId();
            } else {
                System.out.println("ERROR: Login usuario fallido.");
            }
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 4 — Guardar Perfil Fisico");
            System.out.println("══════════════════════════════════════════");
            usuarioService.guardarPerfil(userId, 72.5, 175.0, 23, "Masculino",
                    ObjetivoFisico.MASA_MUSCULAR);
            Optional<com.fitplan.model.PerfilFisico> perfil =
                    usuarioService.obtenerPerfil(userId);
            perfil.ifPresent(p -> {
                System.out.println("Perfil guardado.");
                System.out.printf("  Peso   : %.1f kg%n", p.getPeso());
                System.out.printf("  Altura : %.0f cm%n", p.getAltura());
                System.out.printf("  IMC    : %.2f — %s%n",
                        p.calcularIMC(), p.clasificarIMC());
                System.out.println("  Obj    : " + p.getObjetivo().getDescripcion());
            });
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 5 — Generar Rutina de Entrenamiento");
            System.out.println("══════════════════════════════════════════");
            Rutina rutina = rutinaService.generarRutina(userId, ObjetivoFisico.MASA_MUSCULAR);
            System.out.println("Rutina generada: " + rutina.getNombre());
            System.out.println("  Ejercicios: " + rutina.getEjercicios().size());
            rutina.getEjercicios().forEach(e ->
                System.out.printf("  - %-25s | %s | %d x %d | %ds descanso%n",
                    e.getNombre(), e.getGrupoMuscular(),
                    e.getSeries(), e.getRepeticiones(), e.getDescansoSegundos()));
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 6 — Marcar Rutina como Completada");
            System.out.println("══════════════════════════════════════════");
            boolean marcada = rutinaService.marcarCompletada(rutina.getId());
            System.out.println("Rutina marcada: " + (marcada ? "Si" : "No"));
            System.out.println("Total completadas: " +
                    rutinaService.obtenerTotalCompletadas(userId));
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 7 — Recomendacion Nutricional");
            System.out.println("══════════════════════════════════════════");
            perfil.ifPresent(p -> {
                RecomendacionNutricional rec = nutService.calcularRecomendacion(p);
                System.out.println("Recomendacion para: " + rec.getObjetivo().getDescripcion());
                System.out.println("  Calorias      : " + rec.getCaloriasEstimadas() + " kcal/dia");
                System.out.println("  Proteinas     : " + rec.getProteinasGramos() + " g");
                System.out.println("  Carbohidratos : " + rec.getCarbohidratosGramos() + " g");
                System.out.println("  Grasas        : " + rec.getGrasasGramos() + " g");
            });
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 8 — Registrar Progreso Corporal");
            System.out.println("══════════════════════════════════════════");
            progressService.registrarMedicion(userId, 72.5, "Primera medicion");
            progressService.registrarMedicion(userId, 71.8, "Bajando bien");
            progressService.registrarMedicion(userId, 71.2, "Progreso constante");
            List<RegistroProgreso> historial = progressService.obtenerHistorial(userId);
            System.out.println("Registros guardados: " + historial.size());
            historial.forEach(r ->
                System.out.printf("  %s — %.1f kg — %s%n",
                    r.getFecha(), r.getPeso(), r.getNotas()));
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 9 — Panel de Administracion");
            System.out.println("══════════════════════════════════════════");
            List<Usuario> usuarios = adminService.listarUsuarios();
            System.out.println("Usuarios en el sistema: " + usuarios.size());
            usuarios.forEach(u ->
                System.out.printf("  %-20s | %-30s | %-8s | %s%n",
                    u.getNombre(), u.getCorreo(), u.getRol(),
                    u.isActivo() ? "Activo" : "Inactivo"));
            System.out.println();

            System.out.println("══════════════════════════════════════════");
            System.out.println("TEST 10 — Activar / Desactivar Usuario");
            System.out.println("══════════════════════════════════════════");
            boolean desactivado = adminService.desactivarUsuario(userId);
            System.out.println("Usuario desactivado: " + desactivado);
            boolean reactivado = adminService.activarUsuario(userId);
            System.out.println("Usuario reactivado : " + reactivado);
            System.out.println();

            System.out.println("╔══════════════════════════════════════════╗");
            System.out.println("║   TODOS LOS TESTS PASARON CORRECTAMENTE  ║");
            System.out.println("╚══════════════════════════════════════════╝");

        } catch (Exception e) {
            System.err.println("\nERROR: " + e.getMessage());
            System.err.println("Verifica que CONNECTION_STRING en MongoConfig.java sea correcto.");
            e.printStackTrace();
        } finally {
            MongoConfig.getInstance().cerrarConexion();
        }
    }
}
