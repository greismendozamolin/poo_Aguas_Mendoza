package ec.edu.epn.poo.lab8;

import java.util.Locale;

public abstract class Producto {

    public static final double IVA = 0.15;
    private static int creados = 0;

    private final String nombre;
    private double precio;

    protected Producto(
            String nombre,
            double precio) {

        if (precio <= 0) {
            throw new IllegalArgumentException(
                    "Precio inválido: " + precio
            );
        }

        this.nombre = nombre;
        this.precio = precio;
        creados++;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public static int getCreados() {
        return creados;
    }

    public boolean setPrecio(double precio) {

        if (precio <= 0) {
            return false;
        }

        this.precio = precio;
        return true;
    }

    public double calcularSubtotal(
            int cantidad) {

        return precio * cantidad;
    }

    public double calcularSubtotal(
            int cantidad,
            double descuento) {

        return calcularSubtotal(cantidad)
                * (1 - descuento);
    }

    // LAB S8:
    // ahora vender ya no devuelve boolean.
    public abstract void vender(
            int cantidad)
            throws StockInsuficienteException;

    public abstract boolean isAgotado();

    public abstract String getDisponibilidad();

    @Override
    public String toString() {

        return String.format(
                Locale.US,
                "%s ($%.2f)",
                nombre,
                precio
        );
    }
}