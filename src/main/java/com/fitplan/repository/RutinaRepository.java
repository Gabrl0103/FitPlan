package com.fitplan.repository;

import com.fitplan.config.MongoConfig;
import com.fitplan.model.ObjetivoFisico;
import com.fitplan.model.Rutina;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RutinaRepository {

    private final MongoCollection<Document> collection;

    public RutinaRepository() {
        this.collection = MongoConfig.getInstance()
                .getDatabase()
                .getCollection("rutinas");
    }

    public String insertar(Rutina rutina, List<String> ejercicioIds) {
        Document doc = new Document()
                .append("usuarioId", rutina.getUsuarioId())
                .append("nombre", rutina.getNombre())
                .append("objetivo", rutina.getObjetivo().name())
                .append("fechaCreacion", rutina.getFechaCreacion().toString())
                .append("completada", rutina.isCompletada())
                .append("ejercicioIds", ejercicioIds);
        collection.insertOne(doc);
        return doc.getObjectId("_id").toHexString();
    }

    public List<Rutina> buscarPorUsuario(String usuarioId) {
        List<Rutina> lista = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("usuarioId", usuarioId))) {
            lista.add(mapear(doc));
        }
        return lista;
    }

    public List<String> obtenerEjercicioIds(String rutinaId) {
        Document doc = collection.find(
                Filters.eq("_id", new ObjectId(rutinaId))).first();
        if (doc == null) return new ArrayList<>();
        List<?> raw = doc.getList("ejercicioIds", Object.class);
        List<String> ids = new ArrayList<>();
        if (raw != null) raw.forEach(o -> ids.add(o.toString()));
        return ids;
    }

    public boolean marcarComoCompletada(String rutinaId) {
        var result = collection.updateOne(
                Filters.eq("_id", new ObjectId(rutinaId)),
                Updates.set("completada", true));
        return result.getModifiedCount() > 0;
    }

    public long contarCompletadasPorUsuario(String usuarioId) {
        return collection.countDocuments(
                Filters.and(
                        Filters.eq("usuarioId", usuarioId),
                        Filters.eq("completada", true)));
    }

    private Rutina mapear(Document doc) {
        return new Rutina(
                doc.getObjectId("_id").toHexString(),
                doc.getString("usuarioId"),
                doc.getString("nombre"),
                ObjetivoFisico.valueOf(doc.getString("objetivo")),
                LocalDate.parse(doc.getString("fechaCreacion")),
                doc.getBoolean("completada", false));
    }
}
