package modelo;

public class Sucursal {
    
    private int id;
    private String NombreSucursal;
    private String Localidad;
    private int CupoMaximo;
    private int CuposOcupados;

    public Sucursal(int id, String NombreSucursal, String Localidad, int CupoMaximo) {
        this.id = id;
        this.NombreSucursal = NombreSucursal;
        this.Localidad = Localidad;
        this.CupoMaximo = CupoMaximo;
        this.CuposOcupados = 0;
    }

    public boolean verificarCupoDisponible() {
        if (CuposOcupados < CupoMaximo) {
            return true;
        } else {
            return false;
        }
    }

    public boolean asignarCupo() {
        if (verificarCupoDisponible()) {
            CuposOcupados = CuposOcupados + 1;
            return true;
        } else {
            return false;
        }
    }

    public int getId() {
        return id;
    }

    public String getNombreSucursal() {
        return NombreSucursal;
    }

    public String getLocalidad() {
        return Localidad;
    }

    public int getCupoMaximo() {
        return CupoMaximo;
    }

    public int getCuposOcupados() {
        return CuposOcupados;
    }

    public void setNombreSucursal(String NombreSucursal) {
        this.NombreSucursal = NombreSucursal;
    }

    public void setLocalidad(String Localidad) {
        this.Localidad = Localidad;
    }

    public void setCupoMaximo(int CupoMaximo) {
        this.CupoMaximo = CupoMaximo;
    }

    public void setCuposOcupados(int CuposOcupados) {
        this.CuposOcupados = CuposOcupados;
    }
}