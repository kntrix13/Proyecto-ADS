package interfaces;

import modelo.Reporte;

public interface IReportes {

    Reporte generarReporteGeneral(int TotalNinos, int TotalEmpleados, int TotalPagos, int TotalActividades, int TotalVacunas);

    void mostrarReporte(Reporte reporte);
}