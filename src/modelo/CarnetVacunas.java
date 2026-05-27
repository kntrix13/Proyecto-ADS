package modelo;

import java.util.ArrayList;

public class CarnetVacunas {

    private int id;
    private Nino nino;
    private ArrayList<Vacunacion> listaVacunaciones;

    public CarnetVacunas(int id, Nino nino) {
        this.id = id;
        this.nino = nino;
        this.listaVacunaciones = new ArrayList<>();
    }

    public void agregarVacunacion(Vacunacion vacunacion) {
        listaVacunaciones.add(vacunacion);
    }

    public boolean vacunaYaRegistrada(Vacuna vacuna) {
        for (Vacunacion vacunacion : listaVacunaciones) {
            if (vacunacion.getVacuna().getId() == vacuna.getId()) {
                return true;
            }
        }
        return false;
    }

    public void mostrarVacunaciones() {
        if (listaVacunaciones.isEmpty()) {
            System.out.println("El niño no tiene vacunas registradas.");
        } else {
            System.out.println("Vacunas registradas:");
            for (Vacunacion vacunacion : listaVacunaciones) {
                System.out.println("Vacuna: " + vacunacion.getVacuna().getNombreVacuna());
                System.out.println("Fecha: " + vacunacion.getFechaAplicacion());
                System.out.println("Refuerzo: " + vacunacion.getNumeroRefuerzo());
                System.out.println("--------------------------");
            }
        }
    }

    public int getId() {
        return id;
    }

    public Nino getNino() {
        return nino;
    }

    public ArrayList<Vacunacion> getListaVacunaciones() {
        return listaVacunaciones;
    }

    public void setNino(Nino nino) {
        this.nino = nino;
    }
}