package modelo;

public class Vacunacion {

    private int id;
    private Nino nino;
    private Vacuna vacuna;
    private String FechaAplicacion;
    private int NumeroRefuerzo;

    public Vacunacion(int id, Nino nino, Vacuna vacuna, String FechaAplicacion, int NumeroRefuerzo) {
        this.id = id;
        this.nino = nino;
        this.vacuna = vacuna;
        this.FechaAplicacion = FechaAplicacion;
        this.NumeroRefuerzo = NumeroRefuerzo;
    }

    public int getId() {
        return id;
    }

    public Nino getNino() {
        return nino;
    }

    public Vacuna getVacuna() {
        return vacuna;
    }

    public String getFechaAplicacion() {
        return FechaAplicacion;
    }

    public int getNumeroRefuerzo() {
        return NumeroRefuerzo;
    }

    public void setNino(Nino nino) {
        this.nino = nino;
    }

    public void setVacuna(Vacuna vacuna) {
        this.vacuna = vacuna;
    }

    public void setFechaAplicacion(String FechaAplicacion) {
        this.FechaAplicacion = FechaAplicacion;
    }

    public void setNumeroRefuerzo(int NumeroRefuerzo) {
        this.NumeroRefuerzo = NumeroRefuerzo;
    }
}