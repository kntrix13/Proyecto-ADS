package controlador;

import interfaces.IGestionNinos;
import modelo.Nino;
import modelo.Padre;
import modelo.FamiliaCliente;
import modelo.Sucursal;
import modelo.ListaEspera;

import java.util.ArrayList;

public class ControladorNinos implements IGestionNinos {
    private ArrayList<Nino> listaNinos;
    private ArrayList<Padre> listaPadres;
    private ArrayList<FamiliaCliente> listaFamilias;
    private ArrayList<ListaEspera> listaEspera;

    public ControladorNinos(){
        listaNinos=new ArrayList<>();
        listaPadres=new ArrayList<>();
        listaFamilias=new ArrayList<>();
        listaEspera=new ArrayList<>();
    }

    @Override
    public Nino registrarNino(int id, String NombreCompleto, int edadMeses, String RegistroCivil){
        Nino nino =new Nino (id, NombreCompleto, edadMeses, RegistroCivil);
        listaNinos.add(nino);
        return nino;
    }
    @Override
    public Padre registrarPadre(int id, String NombreCompleto, String Direccion, String Telefono, double Salario){
        Padre padre =new Padre(id, NombreCompleto,Direccion,Telefono,Salario);
        listaPadres.add(padre);
        return padre;
    }
    @Override
    public FamiliaCliente asociarFamiliaCliente(int id, Nino nino, Padre padre){
        FamiliaCliente familia= new FamiliaCliente(id, nino, padre);
        listaFamilias.add(familia);
        return familia;
    }
    @Override
    public boolean asignarCupoSucursal(Nino nino, Sucursal sucursal) {
        if (sucursal.verificarCupoDisponible()) {
        sucursal.asignarCupo();
        return true;
    } else {
        return false;
    }
}

@Override
public ListaEspera registrarEnListaEspera(int id, Nino nino, Sucursal sucursal) {
    ListaEspera espera = new ListaEspera(id, nino, sucursal);
    listaEspera.add(espera);
    return espera;
}

    @Override
    public void mostrarNinosRegistrados(){
        if(listaNinos.isEmpty()){
            System.out.println("No hay niños registrados");
        }else{
            System.out.println("Niños registrados:");
            for(Nino nino : listaNinos){
                System.out.println("ID: " + nino.getId());
                System.out.println("Nombre: " + nino.getNombreCompleto());
                System.out.println("Edad en meses: " + nino.getedadMeses());
                System.out.println("Registro civil: " + nino.getRegistroCivil());
                System.out.println("Clasificación: " + nino.getClasificacion());
                System.out.println("--------------------------");
        }
    }
}

    public int getTotalNinos() {
        return listaNinos.size();
    }

    public int getTotalPadres() {
        return listaPadres.size();
    }

    public int getTotalFamilias() {
        return listaFamilias.size();
    }

    public int getTotalListaEspera() {
        return listaEspera.size();
    }
}
