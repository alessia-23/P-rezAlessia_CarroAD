package controlador;

import hilos.Hilos;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import modelo.Vehiculo;

public class VehiculoControlador {

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtPrecio;

    @FXML
    public void guardarVehiculo() {
        try {
            String codigo = txtCodigo.getText();
            String marca = txtMarca.getText();
            String modelo = txtModelo.getText();
            double precio = Double.parseDouble(txtPrecio.getText());

            Vehiculo vehiculo = new Vehiculo(codigo, marca, modelo, precio);

            Hilos hilo = new Hilos(vehiculo);
            hilo.start();

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Mensaje");
            alerta.setHeaderText(null);
            alerta.setContentText("Vehículo enviado al hilo y guardado en Mongo Atlas");
            alerta.showAndWait();

            limpiarCampos();

        } catch (NumberFormatException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText(null);
            alerta.setContentText("Ingrese un precio válido");
            alerta.showAndWait();
        } catch (Exception e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText(null);
            alerta.setContentText("Ocurrió un error: " + e.getMessage());
            alerta.showAndWait();
        }
    }

    public void limpiarCampos() {
        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtPrecio.clear();
    }
}