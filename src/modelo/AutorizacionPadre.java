package modelo;

public class AutorizacionPadre {

    private int id;
    private Padre padre;
    private Actividad actividad;
    private boolean PadreAcompana;

    public AutorizacionPadre(int id, Padre padre, Actividad actividad, boolean PadreAcompana) {
        this.id = id;
        this.padre = padre;
        this.actividad = actividad;
        this.PadreAcompana = PadreAcompana;
    }

    public boolean validarAcompanamiento() {
        if (PadreAcompana) {
            return true;
        } else {
            return false;
        }
    }

    public int getId() {
        return id;
    }

    public Padre getPadre() {
        return padre;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public boolean getPadreAcompana() {
        return PadreAcompana;
    }

    public void setPadre(Padre padre) {
        this.padre = padre;
    }

    public void setActividad(Actividad actividad) {
        this.actividad = actividad;
    }

    public void setPadreAcompana(boolean PadreAcompana) {
        this.PadreAcompana = PadreAcompana;
    }
}