package ec.edu.epn.poo.proyecto;

public class Objeto {
    private String tipo;
    private String color;
    private String descripcion;

    public Objeto(String tipo, String color, String descripcion) {
        if (!setTipo(tipo) || !setColor(color) ||
                !setDescripcion(descripcion)) {
            throw new IllegalArgumentException("Datos del objeto inválidos.");
        }
    }

    public String getTipo() { return tipo; }
    public String getColor() { return color; }
    public String getDescripcion() { return descripcion; }

    public boolean setTipo(String tipo) {
        if (tipo == null || tipo.isBlank()) return false;
        this.tipo = tipo.trim();
        return true;
    }

    public boolean setColor(String color) {
        if (color == null || color.isBlank()) return false;
        this.color = color.trim();
        return true;
    }

    public boolean setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) return false;
        this.descripcion = descripcion.trim();
        return true;
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo + "\nColor: " + color +
                "\nDescripción: " + descripcion;
    }
}
