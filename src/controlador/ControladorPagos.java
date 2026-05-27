package controlador;

import interfaces.IGestionPagos;
import modelo.Pago;
import modelo.Nino;
import modelo.Padre;

import java.util.ArrayList;

public class ControladorPagos implements IGestionPagos {

    private ArrayList<Pago> listaPagos;

    public ControladorPagos() {
        listaPagos = new ArrayList<>();
    }

    @Override
    public Pago registrarPago(int id, Nino nino, Padre padre, String TipoPago) {
        Pago pago = new Pago(id, nino, padre, TipoPago);
        listaPagos.add(pago);
        return pago;
    }

    @Override
    public void mostrarPagosRegistrados() {
        if (listaPagos.isEmpty()) {
            System.out.println("No hay pagos registrados.");
        } else {
            System.out.println("Pagos registrados:");
            for (Pago pago : listaPagos) {
                System.out.println("ID: " + pago.getId());
                System.out.println("Niño: " + pago.getNino().getNombreCompleto());
                System.out.println("Padre: " + pago.getPadre().getNombreCompleto());
                System.out.println("Tipo de pago: " + pago.getTipoPago());
                System.out.println("Valor: " + pago.getValor());
                System.out.println("--------------------------");
            }
        }
    }

    public int getTotalPagos() {
        return listaPagos.size();
    }
}
