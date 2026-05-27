package modelo;

public class FamiliaCliente {
    private int id;
    private Nino nino;
    private Padre padre;

    public FamiliaCliente(int id, Nino nino, Padre padre){
        this.id = id;
        this.nino = nino;
        this.padre=padre;
    }
    public int getid(){
        return id;
    }
    public Nino nino(){
        return nino;
    }
    public Padre padre(){
        return padre;
    }

    public void setnino(Nino nino){
        this.nino= nino;
    }
    public void setpadre(Padre padre){
        this.padre=padre;
    }


}
