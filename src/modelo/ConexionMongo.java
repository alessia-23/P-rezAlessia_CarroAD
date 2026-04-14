package modelo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {

    private static final String URI = "mongodb+srv://alessia23:Pepito123@cluster0.bx4l5rv.mongodb.net/carro?retryWrites=true&w=majority";

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    public static MongoDatabase conectar() {
        try {
            mongoClient = MongoClients.create(URI);

            // Aquí defines la base de datos
            database = mongoClient.getDatabase("carro");

            System.out.println("Conexión exitosa a Mongo Atlas (DB: carro)");

            return database;

        } catch (Exception e) {
            System.out.println("Error al conectar con Mongo Atlas: " + e.getMessage());
            return null;
        }
    }
}