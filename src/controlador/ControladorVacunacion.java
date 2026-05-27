package controlador;

import interfaces.IGestionVacunacion;
import modelo.Nino;
import modelo.Vacuna;
import modelo.Vacunacion;
import modelo.CarnetVacunas;

import java.util.ArrayList;

public class ControladorVacunacion implements IGestionVacunacion {

    private ArrayList<Vacuna> listaVacunas;
    private ArrayList<Vacunacion> listaVacunaciones;
    private ArrayList<CarnetVacunas> listaCarnets;

    public ControladorVacunacion() {
        listaVacunas = new ArrayList<>();
        listaVacunaciones = new ArrayList<>();
        listaCarnets = new ArrayList<>();
    }

    @Override
    public Vacuna registrarVacuna(int id, String NombreVacuna, String Descripcion, boolean Obligatoria) {
        Vacuna vacuna = new Vacuna(id, NombreVacuna, Descripcion, Obligatoria);
        listaVacunas.add(vacuna);
        return vacuna;
    }

    @Override
    public CarnetVacunas crearCarnetVacunas(int id, Nino nino) {
        CarnetVacunas carnet = new CarnetVacunas(id, nino);
        listaCarnets.add(carnet);
        return carnet;
    }

    @Override
    public Vacunacion registrarVacunacion(int id, Nino nino, Vacuna vacuna, String FechaAplicacion, int NumeroRefuerzo) {
        Vacunacion vacunacion = new Vacunacion(id, nino, vacuna, FechaAplicacion, NumeroRefuerzo);
        listaVacunaciones.add(vacunacion);
        return vacunacion;
    }

    @Override
    public void agregarVacunacionCarnet(CarnetVacunas carnet, Vacunacion vacunacion) {
        carnet.agregarVacunacion(vacunacion);
    }

    @Override
    public void mostrarVacunasCarnet(CarnetVacunas carnet) {
        carnet.mostrarVacunaciones();
    }

    public int getTotalVacunas() {
        return listaVacunas.size();
    }

    public int getTotalVacunaciones() {
        return listaVacunaciones.size();
    }

    public int getTotalCarnets() {
        return listaCarnets.size();
    }
}
