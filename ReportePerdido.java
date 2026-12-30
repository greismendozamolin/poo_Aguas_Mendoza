package ec.edu.epn.poo.proyecto;

public class ReportePerdido extends Reporte {
    public ReportePerdido(Objeto objeto, Usuario usuario, String facultad,
                          String edificio, String sector, String fecha) {
        super(objeto, usuario, facultad, edificio, sector, fecha);
    }

    @Override
    public String getTipoReporte() {
        return "PERDIDO";
    }

    @Override
    public String getTipoContrario() {
        return "ENCONTRADO";
    }
}
