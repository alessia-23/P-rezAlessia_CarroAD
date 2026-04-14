package hilos;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import modelo.ConexionMongo;
import modelo.Vehiculo;
import org.bson.Document;

public class Hilos extends Thread {

    private Vehiculo vehiculo;

    public Hilos(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public void run() {
        System.out.println("Guardando vehículo en un hilo...");
        System.out.println("Código: " + vehiculo.getCodigo());
        System.out.println("Marca: " + vehiculo.getMarca());
        System.out.println("Modelo: " + vehiculo.getModelo());
        System.out.println("Precio: " + vehiculo.getPrecio());

        try {
            MongoDatabase database = ConexionMongo.conectar();

            if (database != null) {
                MongoCollection<Document> coleccion = database.getCollection("vehiculos");

                Document documento = new Document("codigo", vehiculo.getCodigo())
                        .append("marca", vehiculo.getMarca())
                        .append("modelo", vehiculo.getModelo())
                        .append("precio", vehiculo.getPrecio());

                coleccion.insertOne(documento);
                System.out.println("Vehículo guardado en Mongo Atlas correctamente.");
            } else {
                System.out.println("No se pudo conectar a Mongo Atlas.");
            }

            sleep(1000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}