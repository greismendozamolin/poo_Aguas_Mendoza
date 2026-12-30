package ec.edu.epn.poo.proyecto;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.text.Normalizer;

public class SistemaInteligente {

    private String normalizar(String texto) {
        if (texto == null) return "";
        return Normalizer.normalize(texto.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
    }

    public int compararBusqueda(String tipo, String color, String facultad,
                                String edificio, String sector, Reporte r) {
        int puntos = 0;
        if (normalizar(tipo).equals(normalizar(r.getObjeto().getTipo())))
            puntos++;
        if (normalizar(color).equals(normalizar(r.getObjeto().getColor())))
            puntos++;
        if (normalizar(facultad).equals(normalizar(r.getFacultad())))
            puntos++;
        if (normalizar(edificio).equals(normalizar(r.getEdificio())))
            puntos++;
        if (normalizar(sector).equals(normalizar(r.getSector())))
            puntos++;
        return puntos;
    }

    public String obtenerNivelCoincidencia(int puntos) {
        if (puntos >= 4) return "ALTA COINCIDENCIA";
        if (puntos == 3) return "POSIBLE COINCIDENCIA";
        return "BAJA COINCIDENCIA";
    }

    public boolean esCoincidencia(int puntos) {
        return puntos >= 3;
    }

    public List<Reporte> buscarCoincidencias(String tipo, String color,
            String facultad, String edificio, String sector,
            String estadoBuscado, List<Reporte> reportes) {
        List<Reporte> resultados = new ArrayList<>();

        for (Reporte r : reportes) {
            // Solo se comparan reportes del estado contrario.
            if (!r.getTipoReporte().equalsIgnoreCase(estadoBuscado)) {
                continue;
            }

            int puntos = compararBusqueda(tipo, color, facultad,
                    edificio, sector, r);
            if (esCoincidencia(puntos)) {
                resultados.add(r);
            }
        }
        return resultados;
    }
}
