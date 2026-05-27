package modelo;

public class Vacuna {

    private int id;
    private String NombreVacuna;
    private String Descripcion;
    private boolean Obligatoria;

    public Vacuna(int id, String NombreVacuna, String Descripcion, boolean Obligatoria) {
        this.id = id;
        this.NombreVacuna = NombreVacuna;
        this.Descripcion = Descripcion;
        this.Obligatoria = Obligatoria;
    }

    public int getId() {
        return id;
    }

    public String getNombreVacuna() {
        return NombreVacuna;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public boolean getObligatoria() {
        return Obligatoria;
    }

    public void setNombreVacuna(String NombreVacuna) {
        this.NombreVacuna = NombreVacuna;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public void setObligatoria(boolean Obligatoria) {
        this.Obligatoria = Obligatoria;
    }
}