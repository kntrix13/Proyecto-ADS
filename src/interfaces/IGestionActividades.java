package interfaces;

import modelo.Actividad;
import modelo.Recurso;
import modelo.ParticipacionActividad;
import modelo.AutorizacionPadre;
import modelo.Nino;
import modelo.Padre;

public interface IGestionActividades {

    Actividad registrarActividad(int id, String NombreActividad, String Descripcion, double Costo);

    Recurso registrarRecurso(int id, String NombreRecurso, int Cantidad);

    ParticipacionActividad registrarParticipacion(int id, Nino nino, Actividad actividad);

    AutorizacionPadre registrarAutorizacion(int id, Padre padre, Actividad actividad, boolean PadreAcompana);

    double calcularDescuentoAcompanamiento(Actividad actividad, AutorizacionPadre autorizacion);

    void mostrarActividadRegistrada(Actividad actividad);
}