package modelo;

public class Empleado {

    private int id;
    private String NombreCompleto;
    private String Cedula;
    private String Telefono;
    private int Experiencia;
    private boolean Investigacion;
    private double Salario;
    private Cargo cargo;
    private Sucursal sucursal;

    public Empleado(int id, String NombreCompleto, String Cedula, String Telefono, int Experiencia, boolean Investigacion, Cargo cargo, Sucursal sucursal) {
        this.id = id;
        this.NombreCompleto = NombreCompleto;
        this.Cedula = Cedula;
        this.Telefono = Telefono;
        this.Experiencia = Experiencia;
        this.Investigacion = Investigacion;
        this.cargo = cargo;
        this.sucursal = sucursal;
        this.Salario = calcularSalario();
    }

    public double calcularSalario() {
        double salarioBase = 1500000;

        if (Experiencia >= 3) {
            salarioBase = salarioBase + 500000;
        }

        if (Investigacion) {
            salarioBase = salarioBase + 300000;
        }

        return salarioBase;
    }

    public int getId() {
        return id;
    }

    public String getNombreCompleto() {
        return NombreCompleto;
    }

    public String getCedula() {
        return Cedula;
    }

    public String getTelefono() {
        return Telefono;
    }

    public int getExperiencia() {
        return Experiencia;
    }

    public boolean getInvestigacion() {
        return Investigacion;
    }

    public double getSalario() {
        return Salario;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public Sucursal getSucursal() {
        return sucursal;
    }

    public void setNombreCompleto(String NombreCompleto) {
        this.NombreCompleto = NombreCompleto;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public void setExperiencia(int Experiencia) {
        this.Experiencia = Experiencia;
        this.Salario = calcularSalario();
    }

    public void setInvestigacion(boolean Investigacion) {
        this.Investigacion = Investigacion;
        this.Salario = calcularSalario();
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }
}