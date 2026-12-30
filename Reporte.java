package ec.edu.epn.poo.proyecto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public abstract class Reporte {
    private static final String FACULTADES =
            "FC - Facultad de Ciencias\n" +
            "FCA - Facultad de Ciencias Administrativas\n" +
            "FICA - Facultad de Ingeniería Civil y Ambiental\n" +
            "FIEE - Facultad de Ingeniería Eléctrica y Electrónica\n" +
            "FIGP - Facultad de Ingeniería en Geología y Petróleos\n" +
            "FIM - Facultad de Ingeniería Mecánica\n" +
            "FIQA - Facultad de Ingeniería Química y Agroindustria\n" +
            "FIS - Facultad de Ingeniería de Sistemas\n" +
            "ESFOT - Escuela de Formación de Tecnólogos";

    private final Objeto objeto;
    private final Usuario usuario;
    private String facultad;
    private String edificio;
    private String sector;
    private String fecha;

    protected Reporte(Objeto objeto, Usuario usuario, String facultad,
                      String edificio, String sector, String fecha) {
        if (objeto == null || usuario == null ||
                !setFacultad(facultad) || !setEdificio(edificio) ||
                !setSector(sector) || !setFecha(fecha)) {
            throw new IllegalArgumentException("Datos del reporte inválidos.");
        }
        this.objeto = objeto;
        this.usuario = usuario;
    }

    public Objeto getObjeto() { return objeto; }
    public Usuario getUsuario() { return usuario; }
    public String getFacultad() { return facultad; }
    public String getEdificio() { return edificio; }
    public String getSector() { return sector; }
    public String getFecha() { return fecha; }

    public boolean setFacultad(String facultad) {
        if (!facultadValida(facultad)) return false;
        this.facultad = facultad.trim().toUpperCase(Locale.ROOT);
        return true;
    }

    public boolean setEdificio(String edificio) {
        if (edificio == null || edificio.isBlank()) return false;
        this.edificio = edificio.trim();
        return true;
    }

    public boolean setSector(String sector) {
        if (sector == null || sector.isBlank()) return false;
        this.sector = sector.trim();
        return true;
    }

    public boolean setFecha(String fecha) {
        if (!fechaValida(fecha)) return false;
        this.fecha = fecha.trim();
        return true;
    }

    public static String getFacultades() { return FACULTADES; }

    public static boolean facultadValida(String facultad) {
        return facultad != null && facultad.trim()
                .toUpperCase(Locale.ROOT)
                .matches("FC|FCA|FICA|FIEE|FIGP|FIM|FIQA|FIS|ESFOT");
    }

    public static boolean fechaValida(String fecha) {
        if (fecha == null || !fecha.trim().matches("\\d{2}/\\d{2}/\\d{4}"))
            return false;
        try {
            LocalDate.parse(fecha.trim(), DateTimeFormatter
                    .ofPattern("MM/dd/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT));
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public abstract String getTipoReporte();
    public abstract String getTipoContrario();

    @Override
    public String toString() {
        return "Estado: " + getTipoReporte() + "\n" + objeto +
                "\nFacultad: " + facultad + "\nEdificio: " + edificio +
                "\nSector: " + sector + "\nFecha: " + fecha +
                "\n" + usuario;
    }
}
