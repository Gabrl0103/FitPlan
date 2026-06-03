package com.fitplan.repository;

import com.fitplan.config.MongoConfig;
import com.fitplan.model.RegistroProgreso;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import org.bson.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProgressRepository {

    private final MongoCollection<Document> collection;

    public ProgressRepository() {
        this.collection = MongoConfig.getInstance()
                .getDatabase()
                .getCollection("registros_progreso");
    }

    public String insertar(RegistroProgreso registro) {
        Document doc = new Document()
                .append("usuarioId", registro.getUsuarioId())
                .append("fecha", registro.getFecha().toString())
                .append("peso", registro.getPeso())
                .append("notas", registro.getNotas());
        collection.insertOne(doc);
        return doc.getObjectId("_id").toHexString();
    }

    public List<RegistroProgreso> buscarPorUsuario(String usuarioId) {
        List<RegistroProgreso> lista = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("usuarioId", usuarioId))
                .sort(Sorts.ascending("fecha"))) {
            lista.add(mapear(doc));
        }
        return lista;
    }

    public List<RegistroProgreso> buscarUltimos(String usuarioId, int limite) {
        List<RegistroProgreso> lista = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("usuarioId", usuarioId))
                .sort(Sorts.descending("fecha")).limit(limite)) {
            lista.add(mapear(doc));
        }
        return lista;
    }

    private RegistroProgreso mapear(Document doc) {
        return new RegistroProgreso(
                doc.getObjectId("_id").toHexString(),
                doc.getString("usuarioId"),
                LocalDate.parse(doc.getString("fecha")),
                doc.getDouble("peso"),
                doc.getString("notas"));
    }
}
