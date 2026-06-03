package com.fitplan.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;


public class MongoConfig {

    private static final String CONNECTION_STRING =
    "mongodb+srv://gabo0103_db_user:pnC5PilxtvEulhF9@cluster0.soosrgl.mongodb.net/?retryWrites=true&w=majority&appName=Cluster0";

    private static final String DATABASE_NAME = "fitplan";

    private static MongoConfig instance;
    private final MongoClient client;
    private final MongoDatabase database;

    private MongoConfig() {
        this.client   = MongoClients.create(CONNECTION_STRING);
        this.database = client.getDatabase(DATABASE_NAME);
    }

    public static synchronized MongoConfig getInstance() {
        if (instance == null) {
            instance = new MongoConfig();
        }
        return instance;
    }

    public MongoDatabase getDatabase() {
        return database;
    }

    public void cerrarConexion() {
        if (client != null) {
            client.close();
        }
    }
}
