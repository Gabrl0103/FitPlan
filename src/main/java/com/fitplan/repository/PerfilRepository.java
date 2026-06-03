package com.fitplan.repository;

import com.fitplan.config.MongoConfig;
import com.fitplan.model.ObjetivoFisico;
import com.fitplan.model.PerfilFisico;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Optional;

public class PerfilRepository {

    private final MongoCollection<Document> collection;

    public PerfilRepository() {
        this.collection = MongoConfig.getInstance()
                .getDatabase()
                .getCollection("perfiles_fisicos");
    }

    public String guardar(PerfilFisico perfil) {
        Document doc = new Document()
                .append("usuarioId", perfil.getUsuarioId())
                .append("peso", perfil.getPeso())
                .append("altura", perfil.getAltura())
                .append("edad", perfil.getEdad())
                .append("genero", perfil.getGenero())
                .append("objetivo", perfil.getObjetivo().name());

        if (perfil.getId() != null && !perfil.getId().isEmpty()) {
            doc.append("_id", new ObjectId(perfil.getId()));
        }

        collection.replaceOne(
                Filters.eq("usuarioId", perfil.getUsuarioId()),
                doc,
                new ReplaceOptions().upsert(true));

        return doc.containsKey("_id")
                ? doc.getObjectId("_id").toHexString()
                : buscarPorUsuarioId(perfil.getUsuarioId())
                    .map(PerfilFisico::getId).orElse("");
    }

    public Optional<PerfilFisico> buscarPorUsuarioId(String usuarioId) {
        Document doc = collection.find(Filters.eq("usuarioId", usuarioId)).first();
        if (doc != null) return Optional.of(mapear(doc));
        return Optional.empty();
    }

    private PerfilFisico mapear(Document doc) {
        return new PerfilFisico(
                doc.getObjectId("_id").toHexString(),
                doc.getString("usuarioId"),
                doc.getDouble("peso"),
                doc.getDouble("altura"),
                doc.getInteger("edad"),
                doc.getString("genero"),
                ObjetivoFisico.valueOf(doc.getString("objetivo")));
    }
}
