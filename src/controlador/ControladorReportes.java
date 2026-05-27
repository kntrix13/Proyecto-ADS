package controlador;

import interfaces.IReportes;
import modelo.Reporte;

public class ControladorReportes implements IReportes {

    @Override
    public Reporte generarReporteGeneral(int TotalNinos, int TotalEmpleados, int TotalPagos, int TotalActividades, int TotalVacunas) {
        Reporte reporte = new Reporte(
                "Reporte general del sistema",
                TotalNinos,
                TotalEmpleados,
                TotalPagos,
                TotalActividades,
                TotalVacunas
        );

        return reporte;
    }

    @Override
    public void mostrarReporte(Reporte reporte) {
        reporte.mostrarReporte();
    }
}