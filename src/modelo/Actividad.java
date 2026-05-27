package modelo;

public class Actividad {

    private int id;
    private String NombreActividad;
    private String Descripcion;
    private double Costo;
    private double Descuento;

    public Actividad(int id, String NombreActividad, String Descripcion, double Costo) {
        this.id = id;
        this.NombreActividad = NombreActividad;
        this.Descripcion = Descripcion;
        this.Costo = Costo;
        this.Descuento = 0;
    }

    public double calcularDescuentoPadreAcompanante() {
        Descuento = Costo * 0.25;
        return Descuento;
    }

    public double calcularCostoFinal() {
        return Costo - Descuento;
    }

    public int getId() {
        return id;
    }

    public String getNombreActividad() {
        return NombreActividad;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public double getCosto() {
        return Costo;
    }

    public double getDescuento() {
        return Descuento;
    }

    public void setNombreActividad(String NombreActividad) {
        this.NombreActividad = NombreActividad;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public void setCosto(double Costo) {
        this.Costo = Costo;
    }

    public void setDescuento(double Descuento) {
        this.Descuento = Descuento;
    }
}