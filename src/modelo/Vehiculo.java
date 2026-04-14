package modelo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vehiculo {
    private String codigo;
    private String marca;
    private String modelo;
    private double precio;

    public Vehiculo() {
    }

    public Vehiculo(String codigo, String marca, String modelo, double precio) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }
}