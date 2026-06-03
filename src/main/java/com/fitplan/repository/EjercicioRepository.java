package com.fitplan.repository;

import com.fitplan.config.MongoConfig;
import com.fitplan.model.Ejercicio;
import com.fitplan.model.ObjetivoFisico;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class EjercicioRepository {

    private final MongoCollection<Document> collection;

    public EjercicioRepository() {
        this.collection = MongoConfig.getInstance()
                .getDatabase()
                .getCollection("ejercicios");
    }

    public void insertar(Ejercicio ejercicio) {
        Document doc = new Document()
                .append("nombre", ejercicio.getNombre())
                .append("series", ejercicio.getSeries())
                .append("repeticiones", ejercicio.getRepeticiones())
                .append("descansoSegundos", ejercicio.getDescansoSegundos())
                .append("grupoMuscular", ejercicio.getGrupoMuscular())
                .append("objetivo", ejercicio.getObjetivo().name());
        collection.insertOne(doc);
    }

    public List<Ejercicio> buscarPorObjetivo(ObjetivoFisico objetivo) {
        List<Ejercicio> lista = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("objetivo", objetivo.name()))) {
            lista.add(mapear(doc));
        }
        return lista;
    }

    public List<Ejercicio> buscarPorIds(List<String> ids) {
        List<Ejercicio> lista = new ArrayList<>();
        for (String id : ids) {
            Document doc = collection.find(
                    Filters.eq("_id", new org.bson.types.ObjectId(id))).first();
            if (doc != null) lista.add(mapear(doc));
        }
        return lista;
    }

    public long contarTotal() {
        return collection.countDocuments();
    }

    private Ejercicio mapear(Document doc) {
        return new Ejercicio(
                doc.getObjectId("_id").toHexString(),
                doc.getString("nombre"),
                doc.getInteger("series"),
                doc.getInteger("repeticiones"),
                doc.getInteger("descansoSegundos"),
                doc.getString("grupoMuscular"),
                ObjetivoFisico.valueOf(doc.getString("objetivo")));
    }
}
