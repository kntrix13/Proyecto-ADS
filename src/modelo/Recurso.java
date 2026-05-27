package modelo;

public class Recurso {

    private int id;
    private String NombreRecurso;
    private int Cantidad;

    public Recurso(int id, String NombreRecurso, int Cantidad) {
        this.id = id;
        this.NombreRecurso = NombreRecurso;
        this.Cantidad = Cantidad;
    }

    public int getId() {
        return id;
    }

    public String getNombreRecurso() {
        return NombreRecurso;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setNombreRecurso(String NombreRecurso) {
        this.NombreRecurso = NombreRecurso;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }
}