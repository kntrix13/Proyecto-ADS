package modelo;

public class Padre {

    private int id;
    private String NombreCompleto;
    private String Direccion;
    private String Telefono;
    private double Salario;

    public Padre(int id, String NombreCompleto, String Direccion, String Telefono, double Salario){
        this.id = id;
        this.NombreCompleto = NombreCompleto;
        this.Direccion = Direccion;
        this.Telefono = Telefono;
        this.Salario = Salario;
    }

    public int getid(){
        return id;
    }
    public String getNombreCompleto(){
        return NombreCompleto;
    }
    public String getDireccion(){
        return Direccion;
    }
    public String getTelefono(){
        return Telefono;
    }
    public double getSalario(){
        return Salario;
    }
    
    public void setNombreCompleto(String NombreCompleto){
        this.NombreCompleto = NombreCompleto;
    }
    public void setDireccion (String Direccion){
        this.Direccion = Direccion;
    }
    public void setTelefono (String Telefono){
        this.Telefono = Telefono;
    }
    public void setSalario (double Salario){
        this.Salario = Salario;
    }
}
