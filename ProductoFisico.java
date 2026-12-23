package ec.edu.epn.poo.lab8;

import java.util.Locale;

public class ProductoFisico extends Producto {

    private int stock;

    public ProductoFisico(
            String nombre,
            double precio,
            int stock) {

        super(nombre, precio);

        if (stock < 0) {
            throw new IllegalArgumentException(
                    "Stock inválido: " + stock
            );
        }

        this.stock = stock;
    }

    public ProductoFisico(
            String nombre,
            double precio) {

        this(
                nombre,
                precio,
                0
        );
    }

    public int getStock() {
        return stock;
    }

    // Por ahora se mantiene como en Lab 7.
    // Esto cambia después en el desafío 1.
    public boolean reponer(
            int cantidad) {

        if (cantidad <= 0) {
            return false;
        }

        stock += cantidad;
        return true;
    }

    @Override
    public void vender(
            int cantidad)
            throws StockInsuficienteException {

        if (cantidad <= 0) {

            throw new IllegalArgumentException(
                    "Cantidad inválida: "
                    + cantidad
            );
        }

        if (cantidad > stock) {

            throw new StockInsuficienteException(
                    getNombre(),
                    cantidad,
                    stock
            );
        }

        stock -= cantidad;
    }

    @Override
    public boolean isAgotado() {
        return stock == 0;
    }

    @Override
    public String getDisponibilidad() {
        return String.valueOf(stock);
    }

    @Override
    public String toString() {

        return String.format(
                Locale.US,
                "%s ($%.2f, stock %d)",
                getNombre(),
                getPrecio(),
                stock
        );
    }
}