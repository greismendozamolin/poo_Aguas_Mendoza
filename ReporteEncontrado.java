package ec.edu.epn.poo.proyecto;

public class ReporteEncontrado extends Reporte {
    public ReporteEncontrado(Objeto objeto, Usuario usuario, String facultad,
                             String edificio, String sector, String fecha) {
        super(objeto, usuario, facultad, edificio, sector, fecha);
    }

    @Override
    public String getTipoReporte() {
        return "ENCONTRADO";
    }

    @Override
    public String getTipoContrario() {
        return "PERDIDO";
    }
}
