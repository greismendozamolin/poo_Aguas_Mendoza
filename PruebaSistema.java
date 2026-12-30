package ec.edu.epn.poo.proyecto;

import java.util.ArrayList;
import java.util.List;

public class PruebaSistema {
    private static int total = 0;
    private static int aprobadas = 0;

    private static void verificar(String nombre, boolean condicion) {
        total++;
        if (condicion) aprobadas++;
        System.out.println((condicion ? "OK - " : "FALLA - ") + nombre);
    }

    public static void main(String[] args) {
        Objeto objeto = new Objeto("Mochila", "Azul", "Con cierre");
        Usuario usuario = new Usuario("Ana", "ana@example.com", "0991234567");
        verificar("Setter válido actualiza color",
                objeto.setColor("Verde") && objeto.getColor().equals("Verde"));
        verificar("Setter vacío no cambia color",
                !objeto.setColor(" ") && objeto.getColor().equals("Verde"));
        verificar("Teléfono inválido no modifica dato",
                !usuario.setTelefono("123") && usuario.getTelefono().equals("0991234567"));
        verificar("Correo inválido rechazado", !usuario.setCorreo("correo"));
        boolean lanzo = false;
        try {
            new Objeto("", "Azul", "Con cierre");
        } catch (IllegalArgumentException e) {
            lanzo = true;
        }
        verificar("Constructor rechaza datos inválidos", lanzo);

        Reporte perdido = new ReportePerdido(
                objeto, usuario, "fiee", "17", "Aula 022", "12/20/2026");
        Reporte encontrado = new ReporteEncontrado(
                new Objeto("MOCHILA", "verde", "Con cierre"),
                new Usuario("Luis", "luis@example.com", "0981234567"),
                "FIEE", "17", "aula   022", "12/21/2026");
        verificar("Facultad en minúsculas se acepta", perdido.getFacultad().equals("FIEE"));
        verificar("Solo se admiten siglas válidas", !perdido.setFacultad("Eléctrica"));
        verificar("Fecha imposible rechazada", !perdido.setFecha("02/30/2026"));
        verificar("Fecha anterior conservada", perdido.getFecha().equals("12/20/2026"));
        verificar("Heredó ubicación y contacto", perdido.getUsuario() == usuario &&
                perdido.getEdificio().equals("17"));
        verificar("Polimorfismo: estados diferentes", perdido.getTipoReporte().equals("PERDIDO") &&
                encontrado.getTipoReporte().equals("ENCONTRADO"));
        verificar("Polimorfismo: estado contrario", perdido.getTipoContrario().equals("ENCONTRADO") &&
                encontrado.getTipoContrario().equals("PERDIDO"));

        SistemaInteligente sistema = new SistemaInteligente();
        int alta = sistema.compararBusqueda("mochila", "VERDE", "fiee",
                "17", "AULA 022", encontrado);
        int posible = sistema.compararBusqueda("mochila", "verde", "fiee",
                "18", "pasillo", encontrado);
        int baja = sistema.compararBusqueda("mochila", "verde", "FIS",
                "18", "pasillo", encontrado);
        verificar("Alta coincidencia: 5/5", alta == 5 &&
                sistema.obtenerNivelCoincidencia(alta).equals("ALTA COINCIDENCIA"));
        verificar("Posible coincidencia: 3/5", posible == 3 &&
                sistema.obtenerNivelCoincidencia(posible).equals("POSIBLE COINCIDENCIA"));
        verificar("Baja coincidencia: 2/5", baja == 2 &&
                sistema.obtenerNivelCoincidencia(baja).equals("BAJA COINCIDENCIA"));
        verificar("Umbral mínimo de tres puntos",
                !sistema.esCoincidencia(2) && sistema.esCoincidencia(3));
        verificar("4/5 también es alta",
                sistema.obtenerNivelCoincidencia(4).equals("ALTA COINCIDENCIA"));

        List<Reporte> reportes = new ArrayList<>();
        reportes.add(perdido);
        reportes.add(encontrado);
        List<Reporte> resultados = sistema.buscarCoincidencias("mochila", "verde",
                "FIEE", "17", "aula 022", perdido.getTipoContrario(), reportes);
        verificar("Filtra mismo estado y encuentra el contrario",
                resultados.size() == 1 && resultados.get(0) == encontrado);
        verificar("Contacto pertenece al resultado",
                resultados.get(0).getUsuario().getNombre().equals("Luis"));
        verificar("Baja coincidencia no se muestra",
                sistema.buscarCoincidencias("mochila", "verde", "FIS", "18",
                        "pasillo", "ENCONTRADO", reportes).isEmpty());
        verificar("Búsqueda inversa encuentra el perdido",
                sistema.buscarCoincidencias("mochila", "verde", "FIEE", "17",
                        "aula 022", encontrado.getTipoContrario(), reportes)
                        .equals(List.of(perdido)));

        System.out.println("\nPruebas aprobadas: " + aprobadas + "/" + total);
        if (aprobadas != total) throw new AssertionError("Hay pruebas fallidas.");
    }
}
