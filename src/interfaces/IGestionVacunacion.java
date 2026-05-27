package interfaces;

import modelo.Nino;
import modelo.Vacuna;
import modelo.Vacunacion;
import modelo.CarnetVacunas;

public interface IGestionVacunacion {

    Vacuna registrarVacuna(int id, String NombreVacuna, String Descripcion, boolean Obligatoria);

    CarnetVacunas crearCarnetVacunas(int id, Nino nino);

    Vacunacion registrarVacunacion(int id, Nino nino, Vacuna vacuna, String FechaAplicacion, int NumeroRefuerzo);

    void agregarVacunacionCarnet(CarnetVacunas carnet, Vacunacion vacunacion);

    void mostrarVacunasCarnet(CarnetVacunas carnet);
}