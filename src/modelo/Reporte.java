package modelo;

public class Reporte {

    private String NombreReporte;
    private int TotalNinos;
    private int TotalEmpleados;
    private int TotalPagos;
    private int TotalActividades;
    private int TotalVacunas;

    public Reporte(String NombreReporte, int TotalNinos, int TotalEmpleados, int TotalPagos, int TotalActividades, int TotalVacunas) {
        this.NombreReporte = NombreReporte;
        this.TotalNinos = TotalNinos;
        this.TotalEmpleados = TotalEmpleados;
        this.TotalPagos = TotalPagos;
        this.TotalActividades = TotalActividades;
        this.TotalVacunas = TotalVacunas;
    }

    public String getNombreReporte() {
        return NombreReporte;
    }

    public int getTotalNinos() {
        return TotalNinos;
    }

    public int getTotalEmpleados() {
        return TotalEmpleados;
    }

    public int getTotalPagos() {
        return TotalPagos;
    }

    public int getTotalActividades() {
        return TotalActividades;
    }

    public int getTotalVacunas() {
        return TotalVacunas;
    }

    public void mostrarReporte() {
        System.out.println("Reporte: " + NombreReporte);
        System.out.println("Total de niños registrados: " + TotalNinos);
        System.out.println("Total de empleados registrados: " + TotalEmpleados);
        System.out.println("Total de pagos registrados: " + TotalPagos);
        System.out.println("Total de actividades registradas: " + TotalActividades);
        System.out.println("Total de vacunas registradas: " + TotalVacunas);
    }
}