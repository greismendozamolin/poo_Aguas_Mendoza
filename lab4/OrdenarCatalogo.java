package ec.edu.epn.poo.lab4;

import java.util.Locale;

public class OrdenarCatalogo {

    public static void main(String[] args) {

        Producto[] catalogo = {

            new Producto(
                    "Cuaderno",
                    2.50,
                    10,
                    "Papelería"
            ),

            new Producto(
                    "Esfero",
                    0.75,
                    50,
                    "Escritura"
            ),

            new Producto(
                    "Borrador",
                    0.40,
                    30,
                    "Papelería"
            ),

            new Producto(
                    "Regla",
                    1.20,
                    0,
                    "Papelería"
            ),

            new Producto(
                    "Carpeta",
                    3.10,
                    8,
                    "Papelería"
            )
        };

        int intercambios = 0;

        for (int i = 0;
                i < catalogo.length - 1;
                i++) {

            for (int j = 0;
                    j < catalogo.length - 1 - i;
                    j++) {

                if (catalogo[j].precio
                        > catalogo[j + 1].precio) {

                    Producto t = catalogo[j];

                    catalogo[j] =
                            catalogo[j + 1];

                    catalogo[j + 1] = t;

                    intercambios++;
                }
            }
        }

        System.out.println(
                "CATÁLOGO ORDENADO POR PRECIO"
        );

        System.out.printf(
                "%-10s %7s %6s %-12s%n",
                "Producto",
                "Precio",
                "Stock",
                "Categoría"
        );

        for (Producto p : catalogo) {

            System.out.printf(
                    Locale.US,
                    "%-10s %7.2f %6d %-12s%n",
                    p.nombre,
                    p.precio,
                    p.stock,
                    p.categoria
            );
        }

        System.out.println(
                "Intercambios: " + intercambios
        );
    }
}
