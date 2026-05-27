package interfaces;

import modelo.Pago;
import modelo.Nino;
import modelo.Padre;

public interface IGestionPagos {

    Pago registrarPago(int id, Nino nino, Padre padre, String TipoPago);

    void mostrarPagosRegistrados();
}