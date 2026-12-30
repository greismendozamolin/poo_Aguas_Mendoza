package ec.edu.epn.poo.proyecto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Reporte> reportes = new ArrayList<>();
        SistemaInteligente sistema = new SistemaInteligente();
        String opcion;

        do {
            System.out.println("\n=== SISTEMA DE OBJETOS PERDIDOS - EPN ===");
            System.out.println("1. Reportar objeto");
            System.out.println("2. Buscar objeto");
            System.out.println("3. Salir");
            opcion = leerOpcion(sc, "Seleccione una opción: ", "[1-3]");

            switch (opcion) {
                case "1":
                    reportarObjeto(sc, reportes, sistema);
                    break;
                case "2":
                    buscarObjeto(sc, reportes, sistema);
                    break;
                case "3":
                    System.out.println("Saliendo del sistema...");
                    break;
            }
        } while (!opcion.equals("3"));

        sc.close();
    }

    private static void reportarObjeto(Scanner sc, List<Reporte> reportes,
                                       SistemaInteligente sistema) {
        Reporte reporte;

        do {
            System.out.println("\n=== REPORTAR OBJETO ===");
            System.out.println("1. Objeto perdido");
            System.out.println("2. Objeto encontrado");
            String opcion = leerOpcion(sc, "Seleccione una opción: ", "[12]");

            System.out.println("\n=== INFORMACIÓN DEL OBJETO ===");
            String tipo = leerTexto(sc, "Tipo de objeto: ");
            String color = leerTexto(sc, "Color: ");
            String descripcion = leerTexto(sc, "Descripción: ");

            System.out.println("\n=== UBICACIÓN ===");
            String facultad = leerFacultad(sc);
            String edificio = leerTexto(sc, "Edificio: ");
            String sector = leerTexto(sc, "Sector (aula, pasillo, ASO, etc.): ");
            String fecha = leerFecha(sc);

            System.out.println("\n=== DATOS DE CONTACTO ===");
            String nombre = leerTexto(sc, "Nombre: ");
            String correo = leerCorreo(sc);
            String telefono = leerTelefono(sc);

            Objeto objeto = new Objeto(tipo, color, descripcion);
            Usuario usuario = new Usuario(nombre, correo, telefono);

            // Una referencia Reporte admite cualquiera de sus dos hijas.
            if (opcion.equals("1")) {
                reporte = new ReportePerdido(objeto, usuario, facultad,
                        edificio, sector, fecha);
            } else {
                reporte = new ReporteEncontrado(objeto, usuario, facultad,
                        edificio, sector, fecha);
            }
            System.out.println("\n=== RESUMEN ===\n" + reporte);
        } while (!confirmarInformacion(sc));

        reportes.add(reporte);
        System.out.println("Objeto registrado con éxito.");

        // Comparación automática después de confirmar el registro.
        mostrarCoincidencias(sistema, reportes,
                reporte.getObjeto().getTipo(), reporte.getObjeto().getColor(),
                reporte.getFacultad(), reporte.getEdificio(),
                reporte.getSector(), reporte.getTipoContrario());
    }

    private static void buscarObjeto(Scanner sc, List<Reporte> reportes,
                                     SistemaInteligente sistema) {
        if (reportes.isEmpty()) {
            System.out.println("Todavía no existen objetos registrados.");
            return;
        }

        String opcion, tipo, color, facultad, edificio, sector, estadoBuscado;
        do {
            System.out.println("\n=== BUSCAR OBJETO ===");
            System.out.println("1. Perdí un objeto");
            System.out.println("2. Encontré un objeto");
            opcion = leerOpcion(sc, "Seleccione una opción: ", "[12]");
            estadoBuscado = opcion.equals("1") ? "ENCONTRADO" : "PERDIDO";

            tipo = leerTexto(sc, "Tipo de objeto: ");
            color = leerTexto(sc, "Color: ");
            facultad = leerFacultad(sc);
            edificio = leerTexto(sc, "Edificio: ");
            sector = leerTexto(sc, "Sector: ");

            System.out.println("\n=== RESUMEN DE BÚSQUEDA ===");
            System.out.println("Buscando: " + estadoBuscado + "\nTipo: " +
                    tipo + "\nColor: " + color + "\nFacultad: " +
                    facultad + "\nEdificio: " + edificio + "\nSector: " + sector);
        } while (!confirmarInformacion(sc));

        mostrarCoincidencias(sistema, reportes, tipo, color,
                facultad, edificio, sector, estadoBuscado);
    }

    private static void mostrarCoincidencias(SistemaInteligente sistema,
            List<Reporte> reportes, String tipo, String color,
            String facultad, String edificio, String sector, String estadoBuscado) {
        List<Reporte> resultados = sistema.buscarCoincidencias(tipo, color,
                facultad, edificio, sector, estadoBuscado, reportes);

        System.out.println("\n=== RESULTADOS DE COINCIDENCIA ===");
        if (resultados.isEmpty()) {
            System.out.println("No se encontró una coincidencia suficiente.");
            return;
        }

        for (Reporte r : resultados) {
            int puntos = sistema.compararBusqueda(tipo, color, facultad,
                    edificio, sector, r);
            System.out.println("\n" + sistema.obtenerNivelCoincidencia(puntos)
                    + " (" + puntos + "/5)");
            System.out.println(r);
        }
    }

    private static String leerTexto(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String dato = sc.nextLine().trim();
            if (!dato.isBlank()) return dato;
            System.out.println("El campo no puede estar vacío.");
        }
    }

    private static String leerOpcion(Scanner sc, String mensaje, String patron) {
        while (true) {
            String opcion = leerTexto(sc, mensaje);
            if (opcion.matches(patron)) return opcion;
            System.out.println("Opción inválida. Intente nuevamente.");
        }
    }

    private static String leerFacultad(Scanner sc) {
        System.out.println("\nFacultades disponibles:");
        System.out.println(Reporte.getFacultades());
        while (true) {
            String facultad = leerTexto(sc, "Ingrese únicamente la sigla: ");
            if (Reporte.facultadValida(facultad)) return facultad.toUpperCase(java.util.Locale.ROOT);
            System.out.println("Sigla no válida.");
        }
    }

    private static String leerFecha(Scanner sc) {
        while (true) {
            String fecha = leerTexto(sc, "Fecha (MM/DD/AAAA): ");
            if (Reporte.fechaValida(fecha)) return fecha;
            System.out.println("Fecha inválida. Use MM/DD/AAAA.");
        }
    }

    private static String leerCorreo(Scanner sc) {
        while (true) {
            String correo = leerTexto(sc, "Correo: ");
            if (Usuario.correoValido(correo)) return correo;
            System.out.println("Correo inválido.");
        }
    }

    private static String leerTelefono(Scanner sc) {
        while (true) {
            String telefono = leerTexto(sc, "Número telefónico (10 dígitos): ");
            if (Usuario.telefonoValido(telefono)) return telefono;
            System.out.println("Teléfono inválido. Debe contener 10 dígitos.");
        }
    }

    private static boolean confirmarInformacion(Scanner sc) {
        while (true) {
            String respuesta = leerTexto(sc, "¿La información es correcta? (SI/NO): ");
            if (respuesta.equalsIgnoreCase("SI") || respuesta.equalsIgnoreCase("SÍ"))
                return true;
            if (respuesta.equalsIgnoreCase("NO")) return false;
            System.out.println("Escriba SI o NO.");
        }
    }
}
