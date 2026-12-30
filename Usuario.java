package ec.edu.epn.poo.proyecto;

public class Usuario {
    private String nombre;
    private String correo;
    private String telefono;

    public Usuario(String nombre, String correo, String telefono) {
        if (!setNombre(nombre) || !setCorreo(correo) ||
                !setTelefono(telefono)) {
            throw new IllegalArgumentException("Datos de contacto inválidos.");
        }
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }

    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return false;
        this.nombre = nombre.trim();
        return true;
    }

    public boolean setCorreo(String correo) {
        if (!correoValido(correo)) return false;
        this.correo = correo.trim();
        return true;
    }

    public boolean setTelefono(String telefono) {
        if (!telefonoValido(telefono)) return false;
        this.telefono = telefono.trim();
        return true;
    }

    public static boolean correoValido(String correo) {
        return correo != null &&
                correo.trim().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");
    }

    public static boolean telefonoValido(String telefono) {
        return telefono != null && telefono.trim().matches("\\d{10}");
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nCorreo: " + correo +
                "\nTeléfono: " + telefono;
    }
}
