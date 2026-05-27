package modelo;

public class Cargo {

    private int id;
    private String NombreCargo;
    private String Descripcion;

    public Cargo(int id, String NombreCargo, String Descripcion) {
        this.id = id;
        this.NombreCargo = NombreCargo;
        this.Descripcion = Descripcion;
    }

    public int getId() {
        return id;
    }

    public String getNombreCargo() {
        return NombreCargo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setNombreCargo(String NombreCargo) {
        this.NombreCargo = NombreCargo;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }
}