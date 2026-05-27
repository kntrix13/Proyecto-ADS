package controlador;

import interfaces.IGestionActividades;
import modelo.Actividad;
import modelo.Recurso;
import modelo.ParticipacionActividad;
import modelo.AutorizacionPadre;
import modelo.Nino;
import modelo.Padre;

import java.util.ArrayList;

public class ControladorActividades implements IGestionActividades {

    private ArrayList<Actividad> listaActividades;
    private ArrayList<Recurso> listaRecursos;
    private ArrayList<ParticipacionActividad> listaParticipaciones;
    private ArrayList<AutorizacionPadre> listaAutorizaciones;

    public ControladorActividades() {
        listaActividades = new ArrayList<>();
        listaRecursos = new ArrayList<>();
        listaParticipaciones = new ArrayList<>();
        listaAutorizaciones = new ArrayList<>();
    }

    @Override
    public Actividad registrarActividad(int id, String NombreActividad, String Descripcion, double Costo) {
        Actividad actividad = new Actividad(id, NombreActividad, Descripcion, Costo);
        listaActividades.add(actividad);
        return actividad;
    }

    @Override
    public Recurso registrarRecurso(int id, String NombreRecurso, int Cantidad) {
        Recurso recurso = new Recurso(id, NombreRecurso, Cantidad);
        listaRecursos.add(recurso);
        return recurso;
    }

    @Override
    public ParticipacionActividad registrarParticipacion(int id, Nino nino, Actividad actividad) {
        ParticipacionActividad participacion = new ParticipacionActividad(id, nino, actividad);
        listaParticipaciones.add(participacion);
        return participacion;
    }

    @Override
    public AutorizacionPadre registrarAutorizacion(int id, Padre padre, Actividad actividad, boolean PadreAcompana) {
        AutorizacionPadre autorizacion = new AutorizacionPadre(id, padre, actividad, PadreAcompana);
        listaAutorizaciones.add(autorizacion);
        return autorizacion;
    }

    @Override
    public double calcularDescuentoAcompanamiento(Actividad actividad, AutorizacionPadre autorizacion) {
        if (autorizacion.validarAcompanamiento()) {
            return actividad.calcularDescuentoPadreAcompanante();
        } else {
            return 0;
        }
    }

    @Override
    public void mostrarActividadRegistrada(Actividad actividad) {
        System.out.println("Actividad registrada:");
        System.out.println("Nombre: " + actividad.getNombreActividad());
        System.out.println("Descripción: " + actividad.getDescripcion());
        System.out.println("Costo inicial: " + actividad.getCosto());
        System.out.println("Descuento: " + actividad.getDescuento());
        System.out.println("Costo final: " + actividad.calcularCostoFinal());
    }

    public int getTotalActividades() {
        return listaActividades.size();
    }

    public int getTotalRecursos() {
        return listaRecursos.size();
    }

    public int getTotalParticipaciones() {
        return listaParticipaciones.size();
    }

    public int getTotalAutorizaciones() {
        return listaAutorizaciones.size();
    }
}
