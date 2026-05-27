package modelo;

public class ParticipacionActividad {

    private int id;
    private Nino nino;
    private Actividad actividad;

    public ParticipacionActividad(int id, Nino nino, Actividad actividad) {
        this.id = id;
        this.nino = nino;
        this.actividad = actividad;
    }

    public int getId() {
        return id;
    }

    public Nino getNino() {
        return nino;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public void setNino(Nino nino) {
        this.nino = nino;
    }

    public void setActividad(Actividad actividad) {
        this.actividad = actividad;
    }
}