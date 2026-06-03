package com.fitplan.repository;

import com.fitplan.config.MongoConfig;
import com.fitplan.model.Administrador;
import com.fitplan.model.Usuario;
import com.fitplan.model.UsuarioRegular;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioRepository {

    private final MongoCollection<Document> collection;

    public UsuarioRepository() {
        this.collection = MongoConfig.getInstance()
                .getDatabase()
                .getCollection("usuarios");
    }

    public String insertar(String nombre, String correo, String contrasena, String rol) {
        Document doc = new Document()
                .append("nombre", nombre)
                .append("correo", correo)
                .append("contrasena", contrasena)
                .append("rol", rol)
                .append("activo", true);
        collection.insertOne(doc);
        return doc.getObjectId("_id").toHexString();
    }

    public Optional<Usuario> buscarPorCorreo(String correo) {
        Document doc = collection.find(Filters.eq("correo", correo)).first();
        if (doc != null) return Optional.of(mapearUsuario(doc));
        return Optional.empty();
    }

    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        for (Document doc : collection.find()) {
            lista.add(mapearUsuario(doc));
        }
        return lista;
    }

    public boolean actualizarEstado(String usuarioId, boolean activo) {
        var result = collection.updateOne(
                Filters.eq("_id", new ObjectId(usuarioId)),
                Updates.set("activo", activo));
        return result.getModifiedCount() > 0;
    }

    public boolean correoExiste(String correo) {
        return collection.countDocuments(Filters.eq("correo", correo)) > 0;
    }

    private Usuario mapearUsuario(Document doc) {
        String id       = doc.getObjectId("_id").toHexString();
        String nombre   = doc.getString("nombre");
        String correo   = doc.getString("correo");
        String pass     = doc.getString("contrasena");
        String rol      = doc.getString("rol");
        boolean activo  = doc.getBoolean("activo", true);

        return "admin".equals(rol)
                ? new Administrador(id, nombre, correo, pass, activo)
                : new UsuarioRegular(id, nombre, correo, pass, activo);
    }
}
