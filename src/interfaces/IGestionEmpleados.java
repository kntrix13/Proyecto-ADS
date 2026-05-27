package interfaces;

import modelo.Empleado;
import modelo.Cargo;
import modelo.Sucursal;

public interface IGestionEmpleados {

    Cargo registrarCargo(int id, String NombreCargo, String Descripcion);

    Empleado registrarEmpleado(int id, String NombreCompleto, String Cedula, String Telefono, int Experiencia, boolean Investigacion, Cargo cargo, Sucursal sucursal);

    void mostrarEmpleadosRegistrados();
}