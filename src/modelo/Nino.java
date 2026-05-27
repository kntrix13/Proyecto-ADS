package modelo;

public class Nino {
    
    private int id;
    private String NombreCompleto;
    private int edadMeses;
    private String RegistroCivil;
    private String Clasificacion;

public Nino(int id, String NombreCompleto, int edadMeses, String RegistroCivil){

    this.id = id;
    this.NombreCompleto = NombreCompleto;
    this.edadMeses = edadMeses;
    this.RegistroCivil = RegistroCivil;
    this.Clasificacion = ClasificarPorEdad();
}

public String ClasificarPorEdad(){
    if(edadMeses>=0 && edadMeses<=6){
        return "Acostadito";
    }else if (edadMeses >6 && edadMeses<=18){
        return "Aventurero";
    }else if (edadMeses >18 && edadMeses<=24){
        return "Trotamundos";
    }else if (edadMeses >24 && edadMeses <=36){
        return "Jugueton/Aprendiz";
    }else if (edadMeses >36 && edadMeses<=60){
        return "Parvulo";
    }else{
        return "Fuera del rango de la guarderia";
    }
}

    public int getId() {
        return id;
    }

    public String getNombreCompleto(){
        return NombreCompleto;
    }

    public int getedadMeses(){
        return edadMeses;
    }

    public String getRegistroCivil(){
        return RegistroCivil;
    }

    public String getClasificacion(){
        return Clasificacion;
    }

    public void setNombreCompleto(String NombreCompleto){
        this.NombreCompleto = NombreCompleto;
    }

    public void setedadMeses(int edadMeses){
        this.edadMeses = edadMeses;
        this.Clasificacion = ClasificarPorEdad();
    }

    public void setRegistroCivil(String RegistroCivil){
        this.RegistroCivil = RegistroCivil;
    }

}
