package application;

import controlador.ControladorNinos;
import controlador.ControladorVacunacion;
import controlador.ControladorEmpleados;
import controlador.ControladorActividades;
import controlador.ControladorPagos;
import controlador.ControladorReportes;
import modelo.Nino;
import modelo.Padre;
import modelo.FamiliaCliente;
import modelo.Sucursal;
import modelo.ListaEspera;
import modelo.Vacuna;
import modelo.Vacunacion;
import modelo.CarnetVacunas;
import modelo.Cargo;
import modelo.Empleado;
import modelo.Actividad;
import modelo.Recurso;
import modelo.ParticipacionActividad;
import modelo.AutorizacionPadre;
import modelo.Pago;
import modelo.Reporte;
import persistencia.Serializador;
import persistencia.Deserializador;

public class Main {

    public static void main(String[] args) {

        ControladorNinos controladorNinos = new ControladorNinos();

        Nino nino1 = controladorNinos.registrarNino(
                1,
                "Juan Perez",
                10,
                "RC12345"
        );

        Padre padre1 = controladorNinos.registrarPadre(
                1,
                "Carlos Perez",
                "Calle 10 # 5-20",
                "3001234567",
                2500000
        );

        FamiliaCliente familia1 = controladorNinos.asociarFamiliaCliente(
                1,
                nino1,
                padre1
        );

        System.out.println("Registro realizado correctamente.");
        System.out.println("Familia cliente creada con ID: " + familia1.getid());
        System.out.println();

        controladorNinos.mostrarNinosRegistrados();

        Sucursal sucursal1 = new Sucursal(1, "Sucursal Norte", "Usaquen", 1);

        boolean asignado = controladorNinos.asignarCupoSucursal(nino1, sucursal1);

        if (asignado) {
        System.out.println("El niño fue asignado correctamente a la sucursal.");
        System.out.println("Sucursal: " + sucursal1.getNombreSucursal());
        System.out.println("Cupos ocupados: " + sucursal1.getCuposOcupados());
        } else {
        ListaEspera espera1 = controladorNinos.registrarEnListaEspera(1, nino1, sucursal1);
        System.out.println("No hay cupo disponible.");
        System.out.println("El niño fue registrado en lista de espera.");
        System.out.println("Estado: " + espera1.getEstado());
        
}
        System.out.println();
        System.out.println("----- Servicio 3: Registrar vacunación -----");

        ControladorVacunacion controladorVacunacion = new ControladorVacunacion();

        Vacuna vacuna1 = controladorVacunacion.registrarVacuna(
                1,
                "BCG",
                "Vacuna contra la tuberculosis",
                true
        );

        CarnetVacunas carnet1 = controladorVacunacion.crearCarnetVacunas(
                1,
                nino1
        );

        Vacunacion vacunacion1 = controladorVacunacion.registrarVacunacion(
                1,
                nino1,
                vacuna1,
                "24/05/2026",
                0
        );

        controladorVacunacion.agregarVacunacionCarnet(carnet1, vacunacion1);

        System.out.println("Vacunación registrada correctamente.");
        System.out.println("Niño: " + nino1.getNombreCompleto());
        System.out.println("Vacuna aplicada: " + vacuna1.getNombreVacuna());

        controladorVacunacion.mostrarVacunasCarnet(carnet1);
        System.out.println();
        System.out.println("----- Servicio 4: Registrar empleado -----");

        ControladorEmpleados controladorEmpleados = new ControladorEmpleados();

        Cargo cargo1 = controladorEmpleados.registrarCargo(
                1,
                "Pediatra",
                "Empleado encargado del control médico de los niños"
        );

        Empleado empleado1 = controladorEmpleados.registrarEmpleado(
                1,
                "Ana Gomez",
                "1012345678",
                "3104567890",
                4,
                true,
                cargo1,
                sucursal1
        );

        System.out.println("Empleado registrado correctamente.");
        System.out.println("Nombre: " + empleado1.getNombreCompleto());
        System.out.println("Cargo: " + empleado1.getCargo().getNombreCargo());
        System.out.println("Sucursal: " + empleado1.getSucursal().getNombreSucursal());
        System.out.println("Salario calculado: " + empleado1.getSalario());

        controladorEmpleados.mostrarEmpleadosRegistrados();

        System.out.println();
        System.out.println("----- Servicio 5: Registrar actividad -----");

        ControladorActividades controladorActividades = new ControladorActividades();

        Actividad actividad1 = controladorActividades.registrarActividad(
                1,
                "Salida al parque",
                "Actividad recreativa para los niños",
                40000
        );

        Recurso recurso1 = controladorActividades.registrarRecurso(
                1,
                "Balones",
                5
        );

        ParticipacionActividad participacion1 = controladorActividades.registrarParticipacion(
                1,
                nino1,
                actividad1
        );

        AutorizacionPadre autorizacion1 = controladorActividades.registrarAutorizacion(
                1,
                padre1,
                actividad1,
                true
        );

        double descuento = controladorActividades.calcularDescuentoAcompanamiento(
                actividad1,
                autorizacion1
        );

        System.out.println("Actividad registrada correctamente.");
        System.out.println("Recurso registrado: " + recurso1.getNombreRecurso());
        System.out.println("Cantidad del recurso: " + recurso1.getCantidad());
        System.out.println("Niño participante: " + participacion1.getNino().getNombreCompleto());
        System.out.println("Padre acompaña: " + autorizacion1.getPadreAcompana());
        System.out.println("Descuento aplicado: " + descuento);

        controladorActividades.mostrarActividadRegistrada(actividad1);
        System.out.println();
        System.out.println("----- Servicio 6: Registrar pago / pensión -----");

        ControladorPagos controladorPagos = new ControladorPagos();

        Pago pago1 = controladorPagos.registrarPago(
                1,
                nino1,
                padre1,
                "Pension"
        );

        System.out.println("Pago registrado correctamente.");
        System.out.println("Niño: " + pago1.getNino().getNombreCompleto());
        System.out.println("Padre: " + pago1.getPadre().getNombreCompleto());
        System.out.println("Tipo de pago: " + pago1.getTipoPago());
        System.out.println("Valor calculado: " + pago1.getValor());

        controladorPagos.mostrarPagosRegistrados();
        System.out.println();
        System.out.println("----- Servicio 7: Generar reporte general -----");

        ControladorReportes controladorReportes = new ControladorReportes();

        Reporte reporte1 = controladorReportes.generarReporteGeneral(
                1,
                1,
                1,
                1,
                1
        );

        controladorReportes.mostrarReporte(reporte1);
        System.out.println();
        System.out.println("----- Servicio 8: Serialización -----");

        Serializador serializador = new Serializador();

        String contenidoGuardar = "Resumen del sistema\n"
                + "Niño registrado: " + nino1.getNombreCompleto() + "\n"
                + "Clasificación: " + nino1.getClasificacion() + "\n"
                + "Padre: " + padre1.getNombreCompleto() + "\n"
                + "Sucursal: " + sucursal1.getNombreSucursal() + "\n"
                + "Vacuna aplicada: " + vacuna1.getNombreVacuna() + "\n"
                + "Empleado registrado: " + empleado1.getNombreCompleto() + "\n"
                + "Actividad registrada: " + actividad1.getNombreActividad() + "\n"
                + "Pago registrado: " + pago1.getValor() + "\n";

        serializador.guardarTexto("datos_guarderia.txt", contenidoGuardar);

        System.out.println();
        System.out.println("----- Servicio 9: Deserialización -----");

        Deserializador deserializador = new Deserializador();

        String contenidoLeido = deserializador.leerTexto("datos_guarderia.txt");

        System.out.println("Contenido recuperado del archivo:");
        System.out.println(contenidoLeido);
    }
}