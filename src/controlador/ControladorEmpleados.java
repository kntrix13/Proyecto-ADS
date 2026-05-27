package controlador;

import interfaces.IGestionEmpleados;
import modelo.Empleado;
import modelo.Cargo;
import modelo.Sucursal;

import java.util.ArrayList;

public class ControladorEmpleados implements IGestionEmpleados {

    private ArrayList<Empleado> listaEmpleados;
    private ArrayList<Cargo> listaCargos;

    public ControladorEmpleados() {
        listaEmpleados = new ArrayList<>();
        listaCargos = new ArrayList<>();
    }

    @Override
    public Cargo registrarCargo(int id, String NombreCargo, String Descripcion) {
        Cargo cargo = new Cargo(id, NombreCargo, Descripcion);
        listaCargos.add(cargo);
        return cargo;
    }

    @Override
    public Empleado registrarEmpleado(int id, String NombreCompleto, String Cedula, String Telefono, int Experiencia, boolean Investigacion, Cargo cargo, Sucursal sucursal) {
        Empleado empleado = new Empleado(id, NombreCompleto, Cedula, Telefono, Experiencia, Investigacion, cargo, sucursal);
        listaEmpleados.add(empleado);
        return empleado;
    }

    @Override
    public void mostrarEmpleadosRegistrados() {
        if (listaEmpleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
        } else {
            System.out.println("Empleados registrados:");
            for (Empleado empleado : listaEmpleados) {
                System.out.println("ID: " + empleado.getId());
                System.out.println("Nombre: " + empleado.getNombreCompleto());
                System.out.println("Cédula: " + empleado.getCedula());
                System.out.println("Teléfono: " + empleado.getTelefono());
                System.out.println("Experiencia: " + empleado.getExperiencia() + " años");
                System.out.println("Investigación: " + empleado.getInvestigacion());
                System.out.println("Cargo: " + empleado.getCargo().getNombreCargo());
                System.out.println("Sucursal: " + empleado.getSucursal().getNombreSucursal());
                System.out.println("Salario: " + empleado.getSalario());
                System.out.println("--------------------------");
            }
        }
    }

    public int getTotalEmpleados() {
        return listaEmpleados.size();
    }

    public int getTotalCargos() {
        return listaCargos.size();
    }
}
