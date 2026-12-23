package ec.edu.epn.poo.lab8;

public class PruebaPolimorfismo {

    static int ok = 0;
    static int fallas = 0;

    static void verificar(
            String caso,
            boolean condicion) {

        if (condicion) {

            ok++;
            System.out.println(
                    "OK     " + caso
            );

        } else {

            fallas++;
            System.out.println(
                    "FALLA  " + caso
            );
        }
    }

    public static void main(String[] args) {

        Producto[] catalogo = {

                new ProductoFisico(
                        "Cuaderno",
                        2.50,
                        10
                ),

                new ProductoPerecible(
                        "Yogur",
                        1.20,
                        8,
                        2
                ),

                new ProductoDigital(
                        "Tarjeta",
                        10.00,
                        "EPN-2026"
                )
        };

        Producto c = catalogo[0];
        Producto y = catalogo[1];
        Producto t = catalogo[2];

        verificar(
                "1. un Producto[] acepta los tres tipos",
                catalogo.length == 3
        );

        verificar(
                "2. el cuaderno cobra 2 x 2.50 = 5.00",
                Math.abs(
                        c.calcularSubtotal(2)
                        - 5.00
                ) < 1e-9
        );

        verificar(
                "3. el yogur, visto como Producto, cobra 1.68",
                Math.abs(
                        y.calcularSubtotal(2)
                        - 1.68
                ) < 1e-9
        );

        // =====================================
        // CASO 4 - MODIFICADO PARA LAB S8
        // =====================================

        boolean lanzo = false;

        try {

            t.vender(1);

        } catch (
                StockInsuficienteException e) {

            lanzo = true;
        }

        verificar(
                "4. la tarjeta vende sin stock",
                !lanzo
        );

        // =====================================
        // CASO 5
        // =====================================

        verificar(
                "5. la tarjeta no está agotada",
                !t.isAgotado()
        );

        // =====================================
        // CASO 6
        // =====================================

        verificar(
                "6. disponibilidad física y digital",
                c.getDisponibilidad().equals("10")
                        &&
                t.getDisponibilidad().equals(
                        "digital"
                )
        );

        // =====================================
        // CASO 7
        // =====================================

        verificar(
                "7. sobrecarga del yogur = 1.512",
                Math.abs(
                        y.calcularSubtotal(
                                2,
                                0.10
                        )
                        - 1.512
                ) < 1e-9
        );

        // =====================================
        // CASO 8
        // =====================================

        double suma = 0;

        for (Producto p : catalogo) {

            suma +=
                    p.calcularSubtotal(2);
        }

        verificar(
                "8. suma del catálogo = 26.68",
                Math.abs(
                        suma - 26.68
                ) < 1e-9
        );

        // =====================================
        // CASO 9
        // =====================================

        verificar(
                "9. la tarjeta no es un ProductoFisico",
                !(t instanceof ProductoFisico)
        );

        // =====================================
        // CASO 10
        // =====================================

        verificar(
                "10. el yogur se presenta con sus días",
                y.toString().endsWith(
                        "vence en 2 días"
                )
        );

        System.out.printf(
                "%n%d OK · %d FALLA%n",
                ok,
                fallas
        );
    }
}