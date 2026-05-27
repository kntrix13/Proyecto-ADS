package modelo;

public class ListaEspera {
    private int id;
    private Nino nino;
    private Sucursal sucursal;
    private String Estado;

    public ListaEspera(int id, Nino nino, Sucursal sucursal){
        this.id=id;
        this.nino= nino;
        this.sucursal=sucursal;
        this.Estado = "En espera";

    }
    public int getid(){
        return id;
    }

    public Nino getNino(){
        return nino;
    }

    public Sucursal getSucursal(){
        return sucursal;
    }

    public String getEstado(){
        return Estado;
    }

    public void setNino(Nino nino){
        this.nino= nino;
    }

    public void setSucursal(Sucursal sucursal){
        this.sucursal=sucursal;
    }

    public void setEstado(String Estado){
        this.Estado = Estado;
    }
}
