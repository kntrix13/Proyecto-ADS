package interfaces;

import modelo.Nino;
import modelo.Padre;
import modelo.Sucursal;
import modelo.FamiliaCliente;
import modelo.ListaEspera;

public interface IGestionNinos {
    Nino registrarNino (int id, String NombreCompleto, int edadMeses, String RegistroCivil);
    Padre registrarPadre(int id, String NombreCompleto, String Direccion, String Telefono, double Salario);
    FamiliaCliente asociarFamiliaCliente(int id, Nino nino, Padre padre);
    boolean asignarCupoSucursal(Nino nino, Sucursal sucursal);
    ListaEspera registrarEnListaEspera(int id, Nino nino, Sucursal sucursal);

    void mostrarNinosRegistrados();

}
