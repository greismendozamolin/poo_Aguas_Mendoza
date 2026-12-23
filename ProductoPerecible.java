package ec.edu.epn.poo.lab8;

public class ProductoPerecible
        extends ProductoFisico {

    public static final double
            DESCUENTO_POR_VENCER = 0.30;

    public static final int
            DIAS_ALERTA = 3;

    private int diasParaVencer;

    public ProductoPerecible(
            String nombre,
            double precio,
            int stock,
            int diasParaVencer) {

        super(
                nombre,
                precio,
                stock
        );

        if (diasParaVencer < 0) {

            throw new IllegalArgumentException(
                    "Días inválidos: "
                    + diasParaVencer
            );
        }

        this.diasParaVencer =
                diasParaVencer;
    }

    public ProductoPerecible(
            String nombre,
            double precio,
            int diasParaVencer) {

        this(
                nombre,
                precio,
                0,
                diasParaVencer
        );
    }

    public void descartar() {

        if (getStock() == 0) {
            return;
        }

        try {

            vender(
                    getStock()
            );

        } catch (
                StockInsuficienteException e) {

            throw new IllegalStateException(e);
        }
    }

    public int getDiasParaVencer() {
        return diasParaVencer;
    }

    public boolean estaPorVencer() {

        return diasParaVencer
                <= DIAS_ALERTA;
    }

    @Override
    public double calcularSubtotal(
            int cantidad) {

        double subtotal =
                super.calcularSubtotal(
                        cantidad
                );

        if (estaPorVencer()) {

            return subtotal
                    * (1
                    - DESCUENTO_POR_VENCER);
        }

        return subtotal;
    }

    @Override
    public String toString() {

        return super.toString()
                + " · vence en "
                + diasParaVencer
                + " días";
    }
}