package modelo;

public class Pago {

    private int id;
    private Nino nino;
    private Padre padre;
    private String TipoPago;
    private double Valor;

    public Pago(int id, Nino nino, Padre padre, String TipoPago) {
        this.id = id;
        this.nino = nino;
        this.padre = padre;
        this.TipoPago = TipoPago;
        this.Valor = calcularValorPago();
    }

    public double calcularValorPago() {
        return padre.getSalario() * 0.15;
    }

    public int getId() {
        return id;
    }

    public Nino getNino() {
        return nino;
    }

    public Padre getPadre() {
        return padre;
    }

    public String getTipoPago() {
        return TipoPago;
    }

    public double getValor() {
        return Valor;
    }

    public void setTipoPago(String TipoPago) {
        this.TipoPago = TipoPago;
    }

    public void setPadre(Padre padre) {
        this.padre = padre;
        this.Valor = calcularValorPago();
    }

    public void setNino(Nino nino) {
        this.nino = nino;
    }
}