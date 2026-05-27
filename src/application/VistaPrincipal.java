package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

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

public class VistaPrincipal extends Application {

    ControladorNinos controladorNinos = new ControladorNinos();
    ControladorVacunacion controladorVacunacion = new ControladorVacunacion();
    ControladorEmpleados controladorEmpleados = new ControladorEmpleados();
    ControladorActividades controladorActividades = new ControladorActividades();
    ControladorPagos controladorPagos = new ControladorPagos();
    ControladorReportes controladorReportes = new ControladorReportes();

    Nino ninoRegistrado;
    Padre padreRegistrado;
    Sucursal sucursalRegistrada;
    CarnetVacunas carnetRegistrado;
    Vacuna vacunaRegistrada;
    Empleado empleadoRegistrado;
    Actividad actividadRegistrada;
    Pago pagoRegistrado;

    @Override
    public void start(Stage ventanaPrincipal) {

        Label titulo = new Label("Sistema Guardería ADSw");

        Button btnRegistrarNino = new Button("Registrar niño");
        Button btnAsignarCupo = new Button("Asignar cupo y sucursal");
        Button btnRegistrarVacunacion = new Button("Registrar vacunación");
        Button btnRegistrarEmpleado = new Button("Registrar empleado");
        Button btnRegistrarActividad = new Button("Registrar actividad");
        Button btnRegistrarPago = new Button("Registrar pago");
        Button btnGenerarReporte = new Button("Generar reporte");
        Button btnGuardarDatos = new Button("Guardar datos");
        Button btnCargarDatos = new Button("Cargar datos");

        btnRegistrarNino.setPrefWidth(230);
        btnAsignarCupo.setPrefWidth(230);
        btnRegistrarVacunacion.setPrefWidth(230);
        btnRegistrarEmpleado.setPrefWidth(230);
        btnRegistrarActividad.setPrefWidth(230);
        btnRegistrarPago.setPrefWidth(230);
        btnGenerarReporte.setPrefWidth(230);
        btnGuardarDatos.setPrefWidth(230);
        btnCargarDatos.setPrefWidth(230);

        btnRegistrarNino.setOnAction(e -> abrirFormularioNino());
        btnAsignarCupo.setOnAction(e -> abrirFormularioAsignarCupo());
        btnRegistrarVacunacion.setOnAction(e -> abrirFormularioVacunacion());
        btnRegistrarEmpleado.setOnAction(e -> abrirFormularioEmpleado());
        btnRegistrarActividad.setOnAction(e -> abrirFormularioActividad());
        btnRegistrarPago.setOnAction(e -> abrirFormularioPago());
        btnGenerarReporte.setOnAction(e -> generarReporte());
        btnGuardarDatos.setOnAction(e -> guardarDatos());
        btnCargarDatos.setOnAction(e -> cargarDatos());

        VBox contenedor = new VBox(10);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);

        contenedor.getChildren().addAll(
                titulo,
                btnRegistrarNino,
                btnAsignarCupo,
                btnRegistrarVacunacion,
                btnRegistrarEmpleado,
                btnRegistrarActividad,
                btnRegistrarPago,
                btnGenerarReporte,
                btnGuardarDatos,
                btnCargarDatos
        );

        Scene escena = new Scene(contenedor, 400, 500);

        ventanaPrincipal.setTitle("Guardería ADSw");
        ventanaPrincipal.setScene(escena);
        ventanaPrincipal.show();
    }

    private void abrirFormularioNino() {

        Stage ventana = new Stage();
        ventana.setTitle("Registrar niño");

        Label titulo = new Label("Registrar niño");

        TextField txtIdNino = new TextField();
        TextField txtNombreNino = new TextField();
        TextField txtEdadMeses = new TextField();
        TextField txtRegistroCivil = new TextField();

        TextField txtIdPadre = new TextField();
        TextField txtNombrePadre = new TextField();
        TextField txtDireccionPadre = new TextField();
        TextField txtTelefonoPadre = new TextField();
        TextField txtSalarioPadre = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setAlignment(Pos.CENTER);

        formulario.add(new Label("ID niño:"), 0, 0);
        formulario.add(txtIdNino, 1, 0);

        formulario.add(new Label("Nombre niño:"), 0, 1);
        formulario.add(txtNombreNino, 1, 1);

        formulario.add(new Label("Edad en meses:"), 0, 2);
        formulario.add(txtEdadMeses, 1, 2);

        formulario.add(new Label("Registro civil:"), 0, 3);
        formulario.add(txtRegistroCivil, 1, 3);

        formulario.add(new Label("ID padre:"), 0, 4);
        formulario.add(txtIdPadre, 1, 4);

        formulario.add(new Label("Nombre padre:"), 0, 5);
        formulario.add(txtNombrePadre, 1, 5);

        formulario.add(new Label("Dirección padre:"), 0, 6);
        formulario.add(txtDireccionPadre, 1, 6);

        formulario.add(new Label("Teléfono padre:"), 0, 7);
        formulario.add(txtTelefonoPadre, 1, 7);

        formulario.add(new Label("Salario padre:"), 0, 8);
        formulario.add(txtSalarioPadre, 1, 8);

        Button btnRegistrar = new Button("Registrar");

        btnRegistrar.setOnAction(e -> {

            try {
                int idNino = Integer.parseInt(txtIdNino.getText());
                String nombreNino = txtNombreNino.getText();
                int edadMeses = Integer.parseInt(txtEdadMeses.getText());
                String registroCivil = txtRegistroCivil.getText();

                int idPadre = Integer.parseInt(txtIdPadre.getText());
                String nombrePadre = txtNombrePadre.getText();
                String direccionPadre = txtDireccionPadre.getText();
                String telefonoPadre = txtTelefonoPadre.getText();
                double salarioPadre = Double.parseDouble(txtSalarioPadre.getText());

                Nino nino = controladorNinos.registrarNino(idNino, nombreNino, edadMeses, registroCivil);

                Padre padre = controladorNinos.registrarPadre(
                        idPadre,
                        nombrePadre,
                        direccionPadre,
                        telefonoPadre,
                        salarioPadre
                );

                FamiliaCliente familia = controladorNinos.asociarFamiliaCliente(1, nino, padre);

                ninoRegistrado = nino;
                padreRegistrado = padre;

                String mensaje = "Niño registrado correctamente.\n"
                        + "ID familia: " + familia.getid() + "\n"
                        + "Nombre niño: " + nino.getNombreCompleto() + "\n"
                        + "Edad en meses: " + nino.getedadMeses() + "\n"
                        + "Registro civil: " + nino.getRegistroCivil() + "\n"
                        + "Clasificación: " + nino.getClasificacion() + "\n"
                        + "Padre: " + padre.getNombreCompleto();

                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();

            } catch (Exception error) {
                mostrarMensaje("Error", "Revise los datos ingresados.");
            }
        });

        VBox contenedor = new VBox(15);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo, formulario, btnRegistrar);

        Scene escena = new Scene(contenedor, 450, 500);
        ventana.setScene(escena);
        ventana.show();
    }

    private void abrirFormularioAsignarCupo() {

        if (ninoRegistrado == null) {
            mostrarMensaje("Error", "Primero debe registrar un niño.");
            return;
        }

        Stage ventana = new Stage();
        ventana.setTitle("Asignar cupo");

        Label titulo = new Label("Asignar cupo y sucursal");

        TextField txtIdSucursal = new TextField();
        TextField txtNombreSucursal = new TextField();
        TextField txtLocalidad = new TextField();
        TextField txtCupoMaximo = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setAlignment(Pos.CENTER);

        formulario.add(new Label("ID sucursal:"), 0, 0);
        formulario.add(txtIdSucursal, 1, 0);

        formulario.add(new Label("Nombre sucursal:"), 0, 1);
        formulario.add(txtNombreSucursal, 1, 1);

        formulario.add(new Label("Localidad:"), 0, 2);
        formulario.add(txtLocalidad, 1, 2);

        formulario.add(new Label("Cupo máximo:"), 0, 3);
        formulario.add(txtCupoMaximo, 1, 3);

        Button btnAsignar = new Button("Asignar");

        btnAsignar.setOnAction(e -> {

            try {
                int idSucursal = Integer.parseInt(txtIdSucursal.getText());
                String nombreSucursal = txtNombreSucursal.getText();
                String localidad = txtLocalidad.getText();
                int cupoMaximo = Integer.parseInt(txtCupoMaximo.getText());

                Sucursal sucursal = new Sucursal(idSucursal, nombreSucursal, localidad, cupoMaximo);

                boolean asignado = controladorNinos.asignarCupoSucursal(ninoRegistrado, sucursal);

                sucursalRegistrada = sucursal;

                String mensaje;

                if (asignado) {
                    mensaje = "El niño fue asignado correctamente.\n"
                            + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                            + "Sucursal: " + sucursal.getNombreSucursal() + "\n"
                            + "Localidad: " + sucursal.getLocalidad() + "\n"
                            + "Cupos ocupados: " + sucursal.getCuposOcupados();
                } else {
                    ListaEspera espera = controladorNinos.registrarEnListaEspera(1, ninoRegistrado, sucursal);

                    mensaje = "No hay cupo disponible.\n"
                            + "El niño fue registrado en lista de espera.\n"
                            + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                            + "Sucursal: " + sucursal.getNombreSucursal() + "\n"
                            + "Estado: " + espera.getEstado();
                }

                mostrarMensaje("Resultado", mensaje);
                ventana.close();

            } catch (Exception error) {
                mostrarMensaje("Error", "Revise los datos ingresados.");
            }
        });

        VBox contenedor = new VBox(15);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo, formulario, btnAsignar);

        Scene escena = new Scene(contenedor, 420, 300);
        ventana.setScene(escena);
        ventana.show();
    }

    private void abrirFormularioVacunacion() {

        if (ninoRegistrado == null) {
            mostrarMensaje("Error", "Primero debe registrar un niño.");
            return;
        }

        Stage ventana = new Stage();
        ventana.setTitle("Registrar vacunación");

        Label titulo = new Label("Registrar vacunación");

        TextField txtIdVacuna = new TextField();
        TextField txtNombreVacuna = new TextField();
        TextField txtDescripcion = new TextField();
        TextField txtObligatoria = new TextField();
        TextField txtIdCarnet = new TextField();
        TextField txtIdVacunacion = new TextField();
        TextField txtFecha = new TextField();
        TextField txtRefuerzo = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setAlignment(Pos.CENTER);

        formulario.add(new Label("ID vacuna:"), 0, 0);
        formulario.add(txtIdVacuna, 1, 0);

        formulario.add(new Label("Nombre vacuna:"), 0, 1);
        formulario.add(txtNombreVacuna, 1, 1);

        formulario.add(new Label("Descripción:"), 0, 2);
        formulario.add(txtDescripcion, 1, 2);

        formulario.add(new Label("Obligatoria:"), 0, 3);
        formulario.add(txtObligatoria, 1, 3);

        formulario.add(new Label("ID carné:"), 0, 4);
        formulario.add(txtIdCarnet, 1, 4);

        formulario.add(new Label("ID vacunación:"), 0, 5);
        formulario.add(txtIdVacunacion, 1, 5);

        formulario.add(new Label("Fecha:"), 0, 6);
        formulario.add(txtFecha, 1, 6);

        formulario.add(new Label("Número refuerzo:"), 0, 7);
        formulario.add(txtRefuerzo, 1, 7);

        Button btnRegistrar = new Button("Registrar");

        btnRegistrar.setOnAction(e -> {

            try {
                int idVacuna = Integer.parseInt(txtIdVacuna.getText());
                String nombreVacuna = txtNombreVacuna.getText();
                String descripcion = txtDescripcion.getText();
                boolean obligatoria = Boolean.parseBoolean(txtObligatoria.getText());

                int idCarnet = Integer.parseInt(txtIdCarnet.getText());
                int idVacunacion = Integer.parseInt(txtIdVacunacion.getText());
                String fecha = txtFecha.getText();
                int refuerzo = Integer.parseInt(txtRefuerzo.getText());

                Vacuna vacuna = controladorVacunacion.registrarVacuna(
                        idVacuna,
                        nombreVacuna,
                        descripcion,
                        obligatoria
                );

                CarnetVacunas carnet = controladorVacunacion.crearCarnetVacunas(idCarnet, ninoRegistrado);

                Vacunacion vacunacion = controladorVacunacion.registrarVacunacion(
                        idVacunacion,
                        ninoRegistrado,
                        vacuna,
                        fecha,
                        refuerzo
                );

                controladorVacunacion.agregarVacunacionCarnet(carnet, vacunacion);

                vacunaRegistrada = vacuna;
                carnetRegistrado = carnet;

                String mensaje = "Vacunación registrada correctamente.\n"
                        + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                        + "Vacuna: " + vacuna.getNombreVacuna() + "\n"
                        + "Descripción: " + vacuna.getDescripcion() + "\n"
                        + "Obligatoria: " + vacuna.getObligatoria() + "\n"
                        + "Fecha: " + vacunacion.getFechaAplicacion() + "\n"
                        + "Refuerzo: " + vacunacion.getNumeroRefuerzo();

                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();

            } catch (Exception error) {
                mostrarMensaje("Error", "Revise los datos ingresados.");
            }
        });

        VBox contenedor = new VBox(15);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo, formulario, btnRegistrar);

        Scene escena = new Scene(contenedor, 450, 470);
        ventana.setScene(escena);
        ventana.show();
    }

    private void abrirFormularioEmpleado() {

        if (sucursalRegistrada == null) {
            mostrarMensaje("Error", "Primero debe asignar una sucursal.");
            return;
        }

        Stage ventana = new Stage();
        ventana.setTitle("Registrar empleado");

        Label titulo = new Label("Registrar empleado");

        TextField txtIdCargo = new TextField();
        TextField txtNombreCargo = new TextField();
        TextField txtDescripcionCargo = new TextField();

        TextField txtIdEmpleado = new TextField();
        TextField txtNombreEmpleado = new TextField();
        TextField txtCedula = new TextField();
        TextField txtTelefono = new TextField();
        TextField txtExperiencia = new TextField();
        TextField txtInvestigacion = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setAlignment(Pos.CENTER);

        formulario.add(new Label("ID cargo:"), 0, 0);
        formulario.add(txtIdCargo, 1, 0);

        formulario.add(new Label("Nombre cargo:"), 0, 1);
        formulario.add(txtNombreCargo, 1, 1);

        formulario.add(new Label("Descripción cargo:"), 0, 2);
        formulario.add(txtDescripcionCargo, 1, 2);

        formulario.add(new Label("ID empleado:"), 0, 3);
        formulario.add(txtIdEmpleado, 1, 3);

        formulario.add(new Label("Nombre empleado:"), 0, 4);
        formulario.add(txtNombreEmpleado, 1, 4);

        formulario.add(new Label("Cédula:"), 0, 5);
        formulario.add(txtCedula, 1, 5);

        formulario.add(new Label("Teléfono:"), 0, 6);
        formulario.add(txtTelefono, 1, 6);

        formulario.add(new Label("Experiencia:"), 0, 7);
        formulario.add(txtExperiencia, 1, 7);

        formulario.add(new Label("Investigación:"), 0, 8);
        formulario.add(txtInvestigacion, 1, 8);

        Button btnRegistrar = new Button("Registrar");

        btnRegistrar.setOnAction(e -> {

            try {
                int idCargo = Integer.parseInt(txtIdCargo.getText());
                String nombreCargo = txtNombreCargo.getText();
                String descripcionCargo = txtDescripcionCargo.getText();

                int idEmpleado = Integer.parseInt(txtIdEmpleado.getText());
                String nombreEmpleado = txtNombreEmpleado.getText();
                String cedula = txtCedula.getText();
                String telefono = txtTelefono.getText();
                int experiencia = Integer.parseInt(txtExperiencia.getText());
                boolean investigacion = Boolean.parseBoolean(txtInvestigacion.getText());

                Cargo cargo = controladorEmpleados.registrarCargo(idCargo, nombreCargo, descripcionCargo);

                Empleado empleado = controladorEmpleados.registrarEmpleado(
                        idEmpleado,
                        nombreEmpleado,
                        cedula,
                        telefono,
                        experiencia,
                        investigacion,
                        cargo,
                        sucursalRegistrada
                );

                empleadoRegistrado = empleado;

                String mensaje = "Empleado registrado correctamente.\n"
                        + "Nombre: " + empleado.getNombreCompleto() + "\n"
                        + "Cédula: " + empleado.getCedula() + "\n"
                        + "Teléfono: " + empleado.getTelefono() + "\n"
                        + "Cargo: " + empleado.getCargo().getNombreCargo() + "\n"
                        + "Sucursal: " + empleado.getSucursal().getNombreSucursal() + "\n"
                        + "Salario: " + empleado.getSalario();

                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();

            } catch (Exception error) {
                mostrarMensaje("Error", "Revise los datos ingresados.");
            }
        });

        VBox contenedor = new VBox(15);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo, formulario, btnRegistrar);

        Scene escena = new Scene(contenedor, 480, 520);
        ventana.setScene(escena);
        ventana.show();
    }

    private void abrirFormularioActividad() {

        if (ninoRegistrado == null || padreRegistrado == null) {
            mostrarMensaje("Error", "Primero debe registrar un niño y un padre.");
            return;
        }

        Stage ventana = new Stage();
        ventana.setTitle("Registrar actividad");

        Label titulo = new Label("Registrar actividad");

        TextField txtIdActividad = new TextField();
        TextField txtNombreActividad = new TextField();
        TextField txtDescripcion = new TextField();
        TextField txtCosto = new TextField();

        TextField txtIdRecurso = new TextField();
        TextField txtNombreRecurso = new TextField();
        TextField txtCantidadRecurso = new TextField();

        TextField txtIdParticipacion = new TextField();
        TextField txtIdAutorizacion = new TextField();
        TextField txtPadreAcompana = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setAlignment(Pos.CENTER);

        formulario.add(new Label("ID actividad:"), 0, 0);
        formulario.add(txtIdActividad, 1, 0);

        formulario.add(new Label("Nombre actividad:"), 0, 1);
        formulario.add(txtNombreActividad, 1, 1);

        formulario.add(new Label("Descripción:"), 0, 2);
        formulario.add(txtDescripcion, 1, 2);

        formulario.add(new Label("Costo:"), 0, 3);
        formulario.add(txtCosto, 1, 3);

        formulario.add(new Label("ID recurso:"), 0, 4);
        formulario.add(txtIdRecurso, 1, 4);

        formulario.add(new Label("Nombre recurso:"), 0, 5);
        formulario.add(txtNombreRecurso, 1, 5);

        formulario.add(new Label("Cantidad recurso:"), 0, 6);
        formulario.add(txtCantidadRecurso, 1, 6);

        formulario.add(new Label("ID participación:"), 0, 7);
        formulario.add(txtIdParticipacion, 1, 7);

        formulario.add(new Label("ID autorización:"), 0, 8);
        formulario.add(txtIdAutorizacion, 1, 8);

        formulario.add(new Label("Padre acompaña:"), 0, 9);
        formulario.add(txtPadreAcompana, 1, 9);

        Button btnRegistrar = new Button("Registrar");

        btnRegistrar.setOnAction(e -> {

            try {
                int idActividad = Integer.parseInt(txtIdActividad.getText());
                String nombreActividad = txtNombreActividad.getText();
                String descripcion = txtDescripcion.getText();
                double costo = Double.parseDouble(txtCosto.getText());

                int idRecurso = Integer.parseInt(txtIdRecurso.getText());
                String nombreRecurso = txtNombreRecurso.getText();
                int cantidadRecurso = Integer.parseInt(txtCantidadRecurso.getText());

                int idParticipacion = Integer.parseInt(txtIdParticipacion.getText());
                int idAutorizacion = Integer.parseInt(txtIdAutorizacion.getText());
                boolean padreAcompana = Boolean.parseBoolean(txtPadreAcompana.getText());

                Actividad actividad = controladorActividades.registrarActividad(
                        idActividad,
                        nombreActividad,
                        descripcion,
                        costo
                );

                Recurso recurso = controladorActividades.registrarRecurso(
                        idRecurso,
                        nombreRecurso,
                        cantidadRecurso
                );

                ParticipacionActividad participacion = controladorActividades.registrarParticipacion(
                        idParticipacion,
                        ninoRegistrado,
                        actividad
                );

                AutorizacionPadre autorizacion = controladorActividades.registrarAutorizacion(
                        idAutorizacion,
                        padreRegistrado,
                        actividad,
                        padreAcompana
                );

                double descuento = controladorActividades.calcularDescuentoAcompanamiento(
                        actividad,
                        autorizacion
                );

                actividadRegistrada = actividad;

                String mensaje = "Actividad registrada correctamente.\n"
                        + "Actividad: " + actividad.getNombreActividad() + "\n"
                        + "Recurso: " + recurso.getNombreRecurso() + "\n"
                        + "Cantidad recurso: " + recurso.getCantidad() + "\n"
                        + "Niño: " + participacion.getNino().getNombreCompleto() + "\n"
                        + "Padre acompaña: " + autorizacion.getPadreAcompana() + "\n"
                        + "Costo inicial: " + actividad.getCosto() + "\n"
                        + "Descuento: " + descuento + "\n"
                        + "Costo final: " + actividad.calcularCostoFinal();

                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();

            } catch (Exception error) {
                mostrarMensaje("Error", "Revise los datos ingresados.");
            }
        });

        VBox contenedor = new VBox(15);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo, formulario, btnRegistrar);

        Scene escena = new Scene(contenedor, 500, 570);
        ventana.setScene(escena);
        ventana.show();
    }

    private void abrirFormularioPago() {

        if (ninoRegistrado == null || padreRegistrado == null) {
            mostrarMensaje("Error", "Primero debe registrar un niño y un padre.");
            return;
        }

        Stage ventana = new Stage();
        ventana.setTitle("Registrar pago");

        Label titulo = new Label("Registrar pago");

        TextField txtIdPago = new TextField();
        TextField txtTipoPago = new TextField();

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);
        formulario.setAlignment(Pos.CENTER);

        formulario.add(new Label("ID pago:"), 0, 0);
        formulario.add(txtIdPago, 1, 0);

        formulario.add(new Label("Tipo de pago:"), 0, 1);
        formulario.add(txtTipoPago, 1, 1);

        Button btnRegistrar = new Button("Registrar");

        btnRegistrar.setOnAction(e -> {

            try {
                int idPago = Integer.parseInt(txtIdPago.getText());
                String tipoPago = txtTipoPago.getText();

                Pago pago = controladorPagos.registrarPago(
                        idPago,
                        ninoRegistrado,
                        padreRegistrado,
                        tipoPago
                );

                pagoRegistrado = pago;

                String mensaje = "Pago registrado correctamente.\n"
                        + "Niño: " + pago.getNino().getNombreCompleto() + "\n"
                        + "Padre: " + pago.getPadre().getNombreCompleto() + "\n"
                        + "Tipo de pago: " + pago.getTipoPago() + "\n"
                        + "Valor: " + pago.getValor();

                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();

            } catch (Exception error) {
                mostrarMensaje("Error", "Revise los datos ingresados.");
            }
        });

        VBox contenedor = new VBox(15);
        contenedor.setPadding(new Insets(20));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.getChildren().addAll(titulo, formulario, btnRegistrar);

        Scene escena = new Scene(contenedor, 400, 250);
        ventana.setScene(escena);
        ventana.show();
    }

    private void generarReporte() {

        int totalNinos = 0;
        int totalEmpleados = 0;
        int totalPagos = 0;
        int totalActividades = 0;
        int totalVacunas = 0;

        if (ninoRegistrado != null) {
            totalNinos = 1;
        }

        if (empleadoRegistrado != null) {
            totalEmpleados = 1;
        }

        if (pagoRegistrado != null) {
            totalPagos = 1;
        }

        if (actividadRegistrada != null) {
            totalActividades = 1;
        }

        if (vacunaRegistrada != null) {
            totalVacunas = 1;
        }

        Reporte reporte = controladorReportes.generarReporteGeneral(
                totalNinos,
                totalEmpleados,
                totalPagos,
                totalActividades,
                totalVacunas
        );

        String mensaje = "Reporte general del sistema\n"
                + "Total de niños registrados: " + reporte.getTotalNinos() + "\n"
                + "Total de empleados registrados: " + reporte.getTotalEmpleados() + "\n"
                + "Total de pagos registrados: " + reporte.getTotalPagos() + "\n"
                + "Total de actividades registradas: " + reporte.getTotalActividades() + "\n"
                + "Total de vacunas registradas: " + reporte.getTotalVacunas();

        mostrarMensaje("Reporte", mensaje);
    }

    private void guardarDatos() {

        String nombreNino = "";
        String nombrePadre = "";
        String nombreSucursal = "";
        String nombreVacuna = "";
        String nombreEmpleado = "";
        String nombreActividad = "";
        String valorPago = "";

        if (ninoRegistrado != null) {
            nombreNino = ninoRegistrado.getNombreCompleto();
        }

        if (padreRegistrado != null) {
            nombrePadre = padreRegistrado.getNombreCompleto();
        }

        if (sucursalRegistrada != null) {
            nombreSucursal = sucursalRegistrada.getNombreSucursal();
        }

        if (vacunaRegistrada != null) {
            nombreVacuna = vacunaRegistrada.getNombreVacuna();
        }

        if (empleadoRegistrado != null) {
            nombreEmpleado = empleadoRegistrado.getNombreCompleto();
        }

        if (actividadRegistrada != null) {
            nombreActividad = actividadRegistrada.getNombreActividad();
        }

        if (pagoRegistrado != null) {
            valorPago = String.valueOf(pagoRegistrado.getValor());
        }

        String contenidoTexto = "Resumen del sistema\n"
                + "Niño: " + nombreNino + "\n"
                + "Padre: " + nombrePadre + "\n"
                + "Sucursal: " + nombreSucursal + "\n"
                + "Vacuna: " + nombreVacuna + "\n"
                + "Empleado: " + nombreEmpleado + "\n"
                + "Actividad: " + nombreActividad + "\n"
                + "Pago: " + valorPago + "\n";

        String contenidoCSV = "tipo,dato\n"
                + "Nino," + nombreNino + "\n"
                + "Padre," + nombrePadre + "\n"
                + "Sucursal," + nombreSucursal + "\n"
                + "Vacuna," + nombreVacuna + "\n"
                + "Empleado," + nombreEmpleado + "\n"
                + "Actividad," + nombreActividad + "\n"
                + "Pago," + valorPago + "\n";

        String contenidoJSON = "{\n"
                + "  \"nino\": \"" + nombreNino + "\",\n"
                + "  \"padre\": \"" + nombrePadre + "\",\n"
                + "  \"sucursal\": \"" + nombreSucursal + "\",\n"
                + "  \"vacuna\": \"" + nombreVacuna + "\",\n"
                + "  \"empleado\": \"" + nombreEmpleado + "\",\n"
                + "  \"actividad\": \"" + nombreActividad + "\",\n"
                + "  \"pago\": \"" + valorPago + "\"\n"
                + "}";

        try {
            FileWriter archivoTexto = new FileWriter("datos_guarderia.txt");
            archivoTexto.write(contenidoTexto);
            archivoTexto.close();

            FileWriter archivoCSV = new FileWriter("datos_guarderia.csv");
            archivoCSV.write(contenidoCSV);
            archivoCSV.close();

            FileWriter archivoJSON = new FileWriter("datos_guarderia.json");
            archivoJSON.write(contenidoJSON);
            archivoJSON.close();

            mostrarMensaje("Guardar datos", "Datos guardados en TXT, CSV y JSON.");

        } catch (IOException error) {
            mostrarMensaje("Error", "No se pudieron guardar los datos.");
        }
    }

    private void cargarDatos() {

        String contenido = "";

        try {
            BufferedReader lector = new BufferedReader(new FileReader("datos_guarderia.txt"));
            String linea;

            while ((linea = lector.readLine()) != null) {
                contenido = contenido + linea + "\n";
            }

            lector.close();

            mostrarMensaje("Cargar datos", contenido);

        } catch (IOException error) {
            mostrarMensaje("Error", "No se pudieron cargar los datos.");
        }
    }

    private void mostrarMensaje(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(titulo);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}