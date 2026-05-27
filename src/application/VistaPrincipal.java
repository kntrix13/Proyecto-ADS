package application;

import controlador.ControladorActividades;
import controlador.ControladorEmpleados;
import controlador.ControladorNinos;
import controlador.ControladorPagos;
import controlador.ControladorReportes;
import controlador.ControladorVacunacion;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import modelo.Actividad;
import modelo.AutorizacionPadre;
import modelo.Cargo;
import modelo.CarnetVacunas;
import modelo.Empleado;
import modelo.FamiliaCliente;
import modelo.ListaEspera;
import modelo.Nino;
import modelo.Padre;
import modelo.Pago;
import modelo.ParticipacionActividad;
import modelo.Recurso;
import modelo.Reporte;
import modelo.Sucursal;
import modelo.Vacuna;
import modelo.Vacunacion;
import persistencia.Deserializador;
import persistencia.Serializador;

import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.util.Locale;

public class VistaPrincipal extends Application {

    private static final String ARCHIVO_TEXTO = "datos_guarderia.txt";
    private static final String ARCHIVO_CSV = "datos_guarderia.csv";
    private static final String ARCHIVO_JSON = "datos_guarderia.json";

    private final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO"));
    private final Serializador serializador = new Serializador();
    private final Deserializador deserializador = new Deserializador();

    private ControladorNinos controladorNinos = new ControladorNinos();
    private ControladorVacunacion controladorVacunacion = new ControladorVacunacion();
    private ControladorEmpleados controladorEmpleados = new ControladorEmpleados();
    private ControladorActividades controladorActividades = new ControladorActividades();
    private ControladorPagos controladorPagos = new ControladorPagos();
    private ControladorReportes controladorReportes = new ControladorReportes();

    private Nino ninoRegistrado;
    private Padre padreRegistrado;
    private Sucursal sucursalRegistrada;
    private CarnetVacunas carnetRegistrado;
    private Vacuna vacunaRegistrada;
    private Empleado empleadoRegistrado;
    private Actividad actividadRegistrada;
    private Pago pagoRegistrado;

    private Label lblNinos;
    private Label lblEmpleados;
    private Label lblPagos;
    private Label lblActividades;
    private Label lblVacunas;
    private Label lblListaEspera;
    private TextArea areaResultados;

    private int siguienteIdFamilia = 1;
    private int siguienteIdListaEspera = 1;

    @Override
    public void start(Stage ventanaPrincipal) {
        BorderPane raiz = new BorderPane();
        raiz.setStyle("-fx-background-color: #f4f7f4;");
        raiz.setTop(crearEncabezado());
        raiz.setLeft(crearMenuLateral());
        raiz.setCenter(crearPanelCentral());

        Scene escena = new Scene(raiz, 1040, 700);

        ventanaPrincipal.setTitle("Guardería ADSw");
        ventanaPrincipal.setMinWidth(920);
        ventanaPrincipal.setMinHeight(620);
        ventanaPrincipal.setScene(escena);
        ventanaPrincipal.show();

        actualizarResumen();
        registrarAccion("Sistema listo", "Seleccione un servicio del menú para iniciar la demostración funcional del taller.");
    }

    private HBox crearEncabezado() {
        Label titulo = new Label("Guardería ADSw");
        titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");

        Label subtitulo = new Label("Entrega funcional con 7 servicios, reporte y archivos TXT, CSV y JSON");
        subtitulo.setStyle("-fx-font-size: 13px; -fx-text-fill: #55606f;");

        VBox textos = new VBox(3, titulo, subtitulo);
        textos.setAlignment(Pos.CENTER_LEFT);

        Button btnDemo = crearBotonSecundario("Cargar demo");
        btnDemo.setOnAction(e -> cargarDatosDemo());

        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);

        HBox encabezado = new HBox(18, textos, espacio, btnDemo);
        encabezado.setAlignment(Pos.CENTER_LEFT);
        encabezado.setPadding(new Insets(20, 28, 18, 28));
        encabezado.setStyle("-fx-background-color: white; -fx-border-color: transparent transparent #dfe7df transparent;");
        return encabezado;
    }

    private VBox crearMenuLateral() {
        Label servicios = crearTituloSeccion("Servicios");
        Label persistencia = crearTituloSeccion("Persistencia");

        Button btnRegistrarNino = crearBotonMenu("Registrar niño y padre");
        Button btnAsignarCupo = crearBotonMenu("Asignar cupo");
        Button btnRegistrarVacunacion = crearBotonMenu("Registrar vacunación");
        Button btnRegistrarEmpleado = crearBotonMenu("Registrar empleado");
        Button btnRegistrarActividad = crearBotonMenu("Registrar actividad");
        Button btnRegistrarPago = crearBotonMenu("Registrar pago");
        Button btnGenerarReporte = crearBotonMenu("Generar reporte");
        Button btnGuardarDatos = crearBotonMenu("Guardar datos");
        Button btnCargarDatos = crearBotonMenu("Cargar datos");

        btnRegistrarNino.setOnAction(e -> abrirFormularioNino());
        btnAsignarCupo.setOnAction(e -> abrirFormularioAsignarCupo());
        btnRegistrarVacunacion.setOnAction(e -> abrirFormularioVacunacion());
        btnRegistrarEmpleado.setOnAction(e -> abrirFormularioEmpleado());
        btnRegistrarActividad.setOnAction(e -> abrirFormularioActividad());
        btnRegistrarPago.setOnAction(e -> abrirFormularioPago());
        btnGenerarReporte.setOnAction(e -> generarReporte());
        btnGuardarDatos.setOnAction(e -> guardarDatos());
        btnCargarDatos.setOnAction(e -> cargarDatos());

        VBox menu = new VBox(10,
                servicios,
                btnRegistrarNino,
                btnAsignarCupo,
                btnRegistrarVacunacion,
                btnRegistrarEmpleado,
                btnRegistrarActividad,
                btnRegistrarPago,
                btnGenerarReporte,
                persistencia,
                btnGuardarDatos,
                btnCargarDatos
        );
        menu.setPadding(new Insets(22));
        menu.setPrefWidth(270);
        menu.setStyle("-fx-background-color: #ffffff; -fx-border-color: transparent #dfe7df transparent transparent;");
        return menu;
    }

    private ScrollPane crearPanelCentral() {
        VBox contenido = new VBox(18);
        contenido.setPadding(new Insets(24, 28, 28, 28));
        contenido.setStyle("-fx-background-color: transparent;");

        Label tituloPanel = new Label("Panel de seguimiento");
        tituloPanel.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");

        GridPane indicadores = new GridPane();
        indicadores.setHgap(12);
        indicadores.setVgap(12);
        indicadores.getColumnConstraints().addAll(crearColumna(), crearColumna(), crearColumna());

        lblNinos = crearValorIndicador();
        lblEmpleados = crearValorIndicador();
        lblPagos = crearValorIndicador();
        lblActividades = crearValorIndicador();
        lblVacunas = crearValorIndicador();
        lblListaEspera = crearValorIndicador();

        indicadores.add(crearIndicador("Niños", lblNinos, "#2f7d5c"), 0, 0);
        indicadores.add(crearIndicador("Empleados", lblEmpleados, "#3d6478"), 1, 0);
        indicadores.add(crearIndicador("Pagos", lblPagos, "#b8564e"), 2, 0);
        indicadores.add(crearIndicador("Actividades", lblActividades, "#8b6f30"), 0, 1);
        indicadores.add(crearIndicador("Vacunas", lblVacunas, "#5f5c9d"), 1, 1);
        indicadores.add(crearIndicador("Lista espera", lblListaEspera, "#6b7280"), 2, 1);

        Label tituloServicios = crearTituloSeccion("Servicios del taller");
        GridPane matrizServicios = crearMatrizServicios();

        Label tituloResultados = crearTituloSeccion("Resultados");
        areaResultados = new TextArea();
        areaResultados.setEditable(false);
        areaResultados.setWrapText(true);
        areaResultados.setPrefRowCount(12);
        areaResultados.setStyle("-fx-control-inner-background: #fbfcfb; -fx-font-family: 'Consolas'; -fx-font-size: 13px; -fx-text-fill: #1f2937;");

        contenido.getChildren().addAll(tituloPanel, indicadores, tituloServicios, matrizServicios, tituloResultados, areaResultados);

        ScrollPane scroll = new ScrollPane(contenido);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        return scroll;
    }

    private GridPane crearMatrizServicios() {
        GridPane matriz = new GridPane();
        matriz.setHgap(10);
        matriz.setVgap(10);
        matriz.getColumnConstraints().addAll(crearColumna(), crearColumna());

        matriz.add(crearServicio("1. Registro de niños", "Niño, padre y familia cliente"), 0, 0);
        matriz.add(crearServicio("2. Cupos por sucursal", "Asignación o lista de espera"), 1, 0);
        matriz.add(crearServicio("3. Vacunación", "Vacuna, carné y anotación"), 0, 1);
        matriz.add(crearServicio("4. Empleados", "Cargo, experiencia y salario"), 1, 1);
        matriz.add(crearServicio("5. Actividades", "Recurso, autorización y descuento"), 0, 2);
        matriz.add(crearServicio("6. Pagos", "Matrícula o pensión mensual"), 1, 2);
        matriz.add(crearServicio("7. Reportes", "Consolidado general"), 0, 3);
        matriz.add(crearServicio("8-9. Archivos", "Serialización y deserialización"), 1, 3);
        return matriz;
    }

    private VBox crearServicio(String nombre, String detalle) {
        Label lblNombre = new Label(nombre);
        lblNombre.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #243044;");

        Label lblDetalle = new Label(detalle);
        lblDetalle.setWrapText(true);
        lblDetalle.setStyle("-fx-font-size: 12px; -fx-text-fill: #667085;");

        VBox caja = new VBox(5, lblNombre, lblDetalle);
        caja.setPadding(new Insets(14));
        caja.setMinHeight(78);
        caja.setStyle(estiloTarjeta("#ffffff", "#dfe7df"));
        return caja;
    }

    private VBox crearIndicador(String etiqueta, Label valor, String color) {
        Label lblEtiqueta = new Label(etiqueta);
        lblEtiqueta.setStyle("-fx-font-size: 12px; -fx-text-fill: #667085; -fx-font-weight: bold;");
        valor.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        VBox caja = new VBox(4, lblEtiqueta, valor);
        caja.setPadding(new Insets(16));
        caja.setMinHeight(96);
        caja.setStyle(estiloTarjeta("#ffffff", "#dfe7df"));
        return caja;
    }

    private void abrirFormularioNino() {
        Stage ventana = crearVentana("Registrar niño y padre", 520, 610);
        GridPane formulario = crearGridFormulario();

        TextField txtIdNino = crearCampo("Ej. 1");
        TextField txtNombreNino = crearCampo("Nombre completo");
        TextField txtEdadMeses = crearCampo("0 a 60");
        TextField txtRegistroCivil = crearCampo("Registro civil");
        TextField txtIdPadre = crearCampo("Ej. 1");
        TextField txtNombrePadre = crearCampo("Nombre completo");
        TextField txtDireccionPadre = crearCampo("Dirección");
        TextField txtTelefonoPadre = crearCampo("Teléfono");
        TextField txtSalarioPadre = crearCampo("Salario mensual");

        agregarCampo(formulario, "ID niño", txtIdNino, 0);
        agregarCampo(formulario, "Nombre niño", txtNombreNino, 1);
        agregarCampo(formulario, "Edad en meses", txtEdadMeses, 2);
        agregarCampo(formulario, "Registro civil", txtRegistroCivil, 3);
        agregarCampo(formulario, "ID padre", txtIdPadre, 4);
        agregarCampo(formulario, "Nombre padre", txtNombrePadre, 5);
        agregarCampo(formulario, "Dirección padre", txtDireccionPadre, 6);
        agregarCampo(formulario, "Teléfono padre", txtTelefonoPadre, 7);
        agregarCampo(formulario, "Salario padre", txtSalarioPadre, 8);

        Button btnRegistrar = crearBotonPrimario("Registrar");
        btnRegistrar.setOnAction(e -> {
            try {
                int idNino = leerEntero(txtIdNino, "ID niño");
                String nombreNino = leerTexto(txtNombreNino, "Nombre niño");
                int edadMeses = leerEntero(txtEdadMeses, "Edad en meses");
                String registroCivil = leerTexto(txtRegistroCivil, "Registro civil");
                int idPadre = leerEntero(txtIdPadre, "ID padre");
                String nombrePadre = leerTexto(txtNombrePadre, "Nombre padre");
                String direccionPadre = leerTexto(txtDireccionPadre, "Dirección padre");
                String telefonoPadre = leerTexto(txtTelefonoPadre, "Teléfono padre");
                double salarioPadre = leerDouble(txtSalarioPadre, "Salario padre");

                validarRango(edadMeses, 0, 60, "La edad debe estar entre 0 y 60 meses.");

                Nino nino = controladorNinos.registrarNino(idNino, nombreNino, edadMeses, registroCivil);
                Padre padre = controladorNinos.registrarPadre(idPadre, nombrePadre, direccionPadre, telefonoPadre, salarioPadre);
                FamiliaCliente familia = controladorNinos.asociarFamiliaCliente(siguienteIdFamilia++, nino, padre);

                ninoRegistrado = nino;
                padreRegistrado = padre;

                String mensaje = "Registro exitoso\n"
                        + "Familia cliente: " + familia.getid() + "\n"
                        + "Niño: " + nino.getNombreCompleto() + "\n"
                        + "Clasificación: " + nino.getClasificacion() + "\n"
                        + "Padre: " + padre.getNombreCompleto() + "\n"
                        + "Salario base de pago: " + formatoMoneda.format(padre.getSalario());

                actualizarResumen();
                registrarAccion("Servicio 1 - Registro de niño", mensaje);
                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();
            } catch (IllegalArgumentException error) {
                mostrarError(error.getMessage());
            } catch (Exception error) {
                mostrarError("Revise los datos ingresados.");
            }
        });

        mostrarFormulario(ventana, formulario, btnRegistrar);
    }

    private void abrirFormularioAsignarCupo() {
        if (ninoRegistrado == null) {
            mostrarError("Primero registre un niño.");
            return;
        }

        Stage ventana = crearVentana("Asignar cupo y sucursal", 500, 390);
        GridPane formulario = crearGridFormulario();

        TextField txtIdSucursal = crearCampo("Ej. 1");
        TextField txtNombreSucursal = crearCampo("Sucursal Norte");
        TextField txtLocalidad = crearCampo("Localidad");
        TextField txtCupoMaximo = crearCampo("Cupo máximo");

        agregarCampo(formulario, "ID sucursal", txtIdSucursal, 0);
        agregarCampo(formulario, "Nombre sucursal", txtNombreSucursal, 1);
        agregarCampo(formulario, "Localidad", txtLocalidad, 2);
        agregarCampo(formulario, "Cupo máximo", txtCupoMaximo, 3);

        Button btnAsignar = crearBotonPrimario("Asignar");
        btnAsignar.setOnAction(e -> {
            try {
                int idSucursal = leerEntero(txtIdSucursal, "ID sucursal");
                String nombreSucursal = leerTexto(txtNombreSucursal, "Nombre sucursal");
                String localidad = leerTexto(txtLocalidad, "Localidad");
                int cupoMaximo = leerEntero(txtCupoMaximo, "Cupo máximo");
                validarRango(cupoMaximo, 0, 999, "El cupo máximo no puede ser negativo.");

                Sucursal sucursal = new Sucursal(idSucursal, nombreSucursal, localidad, cupoMaximo);
                boolean asignado = controladorNinos.asignarCupoSucursal(ninoRegistrado, sucursal);
                sucursalRegistrada = sucursal;

                String mensaje;
                if (asignado) {
                    mensaje = "Cupo asignado\n"
                            + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                            + "Sucursal: " + sucursal.getNombreSucursal() + "\n"
                            + "Localidad: " + sucursal.getLocalidad() + "\n"
                            + "Cupos ocupados: " + sucursal.getCuposOcupados() + " de " + sucursal.getCupoMaximo();
                } else {
                    ListaEspera espera = controladorNinos.registrarEnListaEspera(siguienteIdListaEspera++, ninoRegistrado, sucursal);
                    mensaje = "Sin cupo disponible\n"
                            + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                            + "Sucursal: " + sucursal.getNombreSucursal() + "\n"
                            + "Estado: " + espera.getEstado();
                }

                actualizarResumen();
                registrarAccion("Servicio 2 - Asignación de cupo", mensaje);
                mostrarMensaje("Resultado", mensaje);
                ventana.close();
            } catch (IllegalArgumentException error) {
                mostrarError(error.getMessage());
            } catch (Exception error) {
                mostrarError("Revise los datos ingresados.");
            }
        });

        mostrarFormulario(ventana, formulario, btnAsignar);
    }

    private void abrirFormularioVacunacion() {
        if (ninoRegistrado == null) {
            mostrarError("Primero registre un niño.");
            return;
        }

        Stage ventana = crearVentana("Registrar vacunación", 520, 560);
        GridPane formulario = crearGridFormulario();

        TextField txtIdVacuna = crearCampo("Ej. 1");
        TextField txtNombreVacuna = crearCampo("BCG");
        TextField txtDescripcion = crearCampo("Enfermedad que previene");
        CheckBox chkObligatoria = new CheckBox("Vacuna obligatoria");
        TextField txtIdCarnet = crearCampo("Ej. 1");
        TextField txtIdVacunacion = crearCampo("Ej. 1");
        TextField txtFecha = crearCampo("dd/mm/aaaa");
        TextField txtRefuerzo = crearCampo("0 para primera vez");

        agregarCampo(formulario, "ID vacuna", txtIdVacuna, 0);
        agregarCampo(formulario, "Nombre vacuna", txtNombreVacuna, 1);
        agregarCampo(formulario, "Descripción", txtDescripcion, 2);
        agregarControl(formulario, "Tipo", chkObligatoria, 3);
        agregarCampo(formulario, "ID carné", txtIdCarnet, 4);
        agregarCampo(formulario, "ID vacunación", txtIdVacunacion, 5);
        agregarCampo(formulario, "Fecha", txtFecha, 6);
        agregarCampo(formulario, "Número refuerzo", txtRefuerzo, 7);

        Button btnRegistrar = crearBotonPrimario("Registrar");
        btnRegistrar.setOnAction(e -> {
            try {
                int idVacuna = leerEntero(txtIdVacuna, "ID vacuna");
                String nombreVacuna = leerTexto(txtNombreVacuna, "Nombre vacuna");
                String descripcion = leerTexto(txtDescripcion, "Descripción");
                int idCarnet = leerEntero(txtIdCarnet, "ID carné");
                int idVacunacion = leerEntero(txtIdVacunacion, "ID vacunación");
                String fecha = leerTexto(txtFecha, "Fecha");
                int refuerzo = leerEntero(txtRefuerzo, "Número refuerzo");
                validarRango(refuerzo, 0, 20, "El número de refuerzo no puede ser negativo.");

                Vacuna vacuna = controladorVacunacion.registrarVacuna(idVacuna, nombreVacuna, descripcion, chkObligatoria.isSelected());
                CarnetVacunas carnet = controladorVacunacion.crearCarnetVacunas(idCarnet, ninoRegistrado);
                Vacunacion vacunacion = controladorVacunacion.registrarVacunacion(idVacunacion, ninoRegistrado, vacuna, fecha, refuerzo);
                controladorVacunacion.agregarVacunacionCarnet(carnet, vacunacion);

                vacunaRegistrada = vacuna;
                carnetRegistrado = carnet;

                String mensaje = "Vacunación registrada\n"
                        + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                        + "Vacuna: " + vacuna.getNombreVacuna() + "\n"
                        + "Obligatoria: " + textoBooleano(vacuna.getObligatoria()) + "\n"
                        + "Fecha: " + vacunacion.getFechaAplicacion() + "\n"
                        + "Refuerzo: " + vacunacion.getNumeroRefuerzo();

                actualizarResumen();
                registrarAccion("Servicio 3 - Vacunación", mensaje);
                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();
            } catch (IllegalArgumentException error) {
                mostrarError(error.getMessage());
            } catch (Exception error) {
                mostrarError("Revise los datos ingresados.");
            }
        });

        mostrarFormulario(ventana, formulario, btnRegistrar);
    }

    private void abrirFormularioEmpleado() {
        if (sucursalRegistrada == null) {
            mostrarError("Primero asigne una sucursal.");
            return;
        }

        Stage ventana = crearVentana("Registrar empleado", 540, 620);
        GridPane formulario = crearGridFormulario();

        TextField txtIdCargo = crearCampo("Ej. 1");
        TextField txtNombreCargo = crearCampo("Pediatra");
        TextField txtDescripcionCargo = crearCampo("Responsabilidad principal");
        TextField txtIdEmpleado = crearCampo("Ej. 1");
        TextField txtNombreEmpleado = crearCampo("Nombre completo");
        TextField txtCedula = crearCampo("Cédula");
        TextField txtTelefono = crearCampo("Teléfono");
        TextField txtExperiencia = crearCampo("Años de experiencia");
        CheckBox chkInvestigacion = new CheckBox("Ha desarrollado investigación");

        agregarCampo(formulario, "ID cargo", txtIdCargo, 0);
        agregarCampo(formulario, "Nombre cargo", txtNombreCargo, 1);
        agregarCampo(formulario, "Descripción cargo", txtDescripcionCargo, 2);
        agregarCampo(formulario, "ID empleado", txtIdEmpleado, 3);
        agregarCampo(formulario, "Nombre empleado", txtNombreEmpleado, 4);
        agregarCampo(formulario, "Cédula", txtCedula, 5);
        agregarCampo(formulario, "Teléfono", txtTelefono, 6);
        agregarCampo(formulario, "Experiencia", txtExperiencia, 7);
        agregarControl(formulario, "Investigación", chkInvestigacion, 8);

        Button btnRegistrar = crearBotonPrimario("Registrar");
        btnRegistrar.setOnAction(e -> {
            try {
                int idCargo = leerEntero(txtIdCargo, "ID cargo");
                String nombreCargo = leerTexto(txtNombreCargo, "Nombre cargo");
                String descripcionCargo = leerTexto(txtDescripcionCargo, "Descripción cargo");
                int idEmpleado = leerEntero(txtIdEmpleado, "ID empleado");
                String nombreEmpleado = leerTexto(txtNombreEmpleado, "Nombre empleado");
                String cedula = leerTexto(txtCedula, "Cédula");
                String telefono = leerTexto(txtTelefono, "Teléfono");
                int experiencia = leerEntero(txtExperiencia, "Experiencia");
                validarRango(experiencia, 0, 80, "La experiencia no puede ser negativa.");

                Cargo cargo = controladorEmpleados.registrarCargo(idCargo, nombreCargo, descripcionCargo);
                Empleado empleado = controladorEmpleados.registrarEmpleado(
                        idEmpleado,
                        nombreEmpleado,
                        cedula,
                        telefono,
                        experiencia,
                        chkInvestigacion.isSelected(),
                        cargo,
                        sucursalRegistrada
                );

                empleadoRegistrado = empleado;

                String mensaje = "Empleado registrado\n"
                        + "Nombre: " + empleado.getNombreCompleto() + "\n"
                        + "Cargo: " + empleado.getCargo().getNombreCargo() + "\n"
                        + "Sucursal: " + empleado.getSucursal().getNombreSucursal() + "\n"
                        + "Experiencia: " + empleado.getExperiencia() + " años\n"
                        + "Investigación: " + textoBooleano(empleado.getInvestigacion()) + "\n"
                        + "Salario: " + formatoMoneda.format(empleado.getSalario());

                actualizarResumen();
                registrarAccion("Servicio 4 - Empleados", mensaje);
                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();
            } catch (IllegalArgumentException error) {
                mostrarError(error.getMessage());
            } catch (Exception error) {
                mostrarError("Revise los datos ingresados.");
            }
        });

        mostrarFormulario(ventana, formulario, btnRegistrar);
    }

    private void abrirFormularioActividad() {
        if (ninoRegistrado == null || padreRegistrado == null) {
            mostrarError("Primero registre un niño y un padre.");
            return;
        }

        Stage ventana = crearVentana("Registrar actividad", 560, 660);
        GridPane formulario = crearGridFormulario();

        TextField txtIdActividad = crearCampo("Ej. 1");
        TextField txtNombreActividad = crearCampo("Salida al parque");
        TextField txtDescripcion = crearCampo("Descripción");
        TextField txtCosto = crearCampo("Costo");
        TextField txtIdRecurso = crearCampo("Ej. 1");
        TextField txtNombreRecurso = crearCampo("Recurso");
        TextField txtCantidadRecurso = crearCampo("Cantidad");
        TextField txtIdParticipacion = crearCampo("Ej. 1");
        TextField txtIdAutorizacion = crearCampo("Ej. 1");
        CheckBox chkPadreAcompana = new CheckBox("Padre acompaña la actividad");

        agregarCampo(formulario, "ID actividad", txtIdActividad, 0);
        agregarCampo(formulario, "Nombre actividad", txtNombreActividad, 1);
        agregarCampo(formulario, "Descripción", txtDescripcion, 2);
        agregarCampo(formulario, "Costo", txtCosto, 3);
        agregarCampo(formulario, "ID recurso", txtIdRecurso, 4);
        agregarCampo(formulario, "Nombre recurso", txtNombreRecurso, 5);
        agregarCampo(formulario, "Cantidad recurso", txtCantidadRecurso, 6);
        agregarCampo(formulario, "ID participación", txtIdParticipacion, 7);
        agregarCampo(formulario, "ID autorización", txtIdAutorizacion, 8);
        agregarControl(formulario, "Acompañamiento", chkPadreAcompana, 9);

        Button btnRegistrar = crearBotonPrimario("Registrar");
        btnRegistrar.setOnAction(e -> {
            try {
                int idActividad = leerEntero(txtIdActividad, "ID actividad");
                String nombreActividad = leerTexto(txtNombreActividad, "Nombre actividad");
                String descripcion = leerTexto(txtDescripcion, "Descripción");
                double costo = leerDouble(txtCosto, "Costo");
                int idRecurso = leerEntero(txtIdRecurso, "ID recurso");
                String nombreRecurso = leerTexto(txtNombreRecurso, "Nombre recurso");
                int cantidadRecurso = leerEntero(txtCantidadRecurso, "Cantidad recurso");
                int idParticipacion = leerEntero(txtIdParticipacion, "ID participación");
                int idAutorizacion = leerEntero(txtIdAutorizacion, "ID autorización");
                validarRango(cantidadRecurso, 0, 9999, "La cantidad del recurso no puede ser negativa.");

                Actividad actividad = controladorActividades.registrarActividad(idActividad, nombreActividad, descripcion, costo);
                Recurso recurso = controladorActividades.registrarRecurso(idRecurso, nombreRecurso, cantidadRecurso);
                ParticipacionActividad participacion = controladorActividades.registrarParticipacion(idParticipacion, ninoRegistrado, actividad);
                AutorizacionPadre autorizacion = controladorActividades.registrarAutorizacion(
                        idAutorizacion,
                        padreRegistrado,
                        actividad,
                        chkPadreAcompana.isSelected()
                );

                double descuento = controladorActividades.calcularDescuentoAcompanamiento(actividad, autorizacion);
                actividadRegistrada = actividad;

                String mensaje = "Actividad registrada\n"
                        + "Actividad: " + actividad.getNombreActividad() + "\n"
                        + "Recurso: " + recurso.getNombreRecurso() + " (" + recurso.getCantidad() + ")\n"
                        + "Niño participante: " + participacion.getNino().getNombreCompleto() + "\n"
                        + "Padre acompaña: " + textoBooleano(autorizacion.getPadreAcompana()) + "\n"
                        + "Costo inicial: " + formatoMoneda.format(actividad.getCosto()) + "\n"
                        + "Descuento: " + formatoMoneda.format(descuento) + "\n"
                        + "Costo final: " + formatoMoneda.format(actividad.calcularCostoFinal());

                actualizarResumen();
                registrarAccion("Servicio 5 - Actividades", mensaje);
                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();
            } catch (IllegalArgumentException error) {
                mostrarError(error.getMessage());
            } catch (Exception error) {
                mostrarError("Revise los datos ingresados.");
            }
        });

        mostrarFormulario(ventana, formulario, btnRegistrar);
    }

    private void abrirFormularioPago() {
        if (ninoRegistrado == null || padreRegistrado == null) {
            mostrarError("Primero registre un niño y un padre.");
            return;
        }

        Stage ventana = crearVentana("Registrar pago", 460, 300);
        GridPane formulario = crearGridFormulario();

        TextField txtIdPago = crearCampo("Ej. 1");
        ComboBox<String> cmbTipoPago = new ComboBox<>();
        cmbTipoPago.getItems().addAll("Matrícula", "Pensión mensual", "Jornada adicional", "Hora extra");
        cmbTipoPago.getSelectionModel().select("Pensión mensual");
        cmbTipoPago.setMaxWidth(Double.MAX_VALUE);

        agregarCampo(formulario, "ID pago", txtIdPago, 0);
        agregarControl(formulario, "Tipo de pago", cmbTipoPago, 1);

        Button btnRegistrar = crearBotonPrimario("Registrar");
        btnRegistrar.setOnAction(e -> {
            try {
                int idPago = leerEntero(txtIdPago, "ID pago");
                String tipoPago = cmbTipoPago.getSelectionModel().getSelectedItem();

                Pago pago = controladorPagos.registrarPago(idPago, ninoRegistrado, padreRegistrado, tipoPago);
                pagoRegistrado = pago;

                String mensaje = "Pago registrado\n"
                        + "Niño: " + pago.getNino().getNombreCompleto() + "\n"
                        + "Padre: " + pago.getPadre().getNombreCompleto() + "\n"
                        + "Tipo de pago: " + pago.getTipoPago() + "\n"
                        + "Valor calculado (15% del salario): " + formatoMoneda.format(pago.getValor());

                actualizarResumen();
                registrarAccion("Servicio 6 - Pagos", mensaje);
                mostrarMensaje("Registro exitoso", mensaje);
                ventana.close();
            } catch (IllegalArgumentException error) {
                mostrarError(error.getMessage());
            } catch (Exception error) {
                mostrarError("Revise los datos ingresados.");
            }
        });

        mostrarFormulario(ventana, formulario, btnRegistrar);
    }

    private void generarReporte() {
        Reporte reporte = controladorReportes.generarReporteGeneral(
                controladorNinos.getTotalNinos(),
                controladorEmpleados.getTotalEmpleados(),
                controladorPagos.getTotalPagos(),
                controladorActividades.getTotalActividades(),
                controladorVacunacion.getTotalVacunas()
        );

        String mensaje = "Reporte general del sistema\n"
                + "Total de niños registrados: " + reporte.getTotalNinos() + "\n"
                + "Total de empleados registrados: " + reporte.getTotalEmpleados() + "\n"
                + "Total de pagos registrados: " + reporte.getTotalPagos() + "\n"
                + "Total de actividades registradas: " + reporte.getTotalActividades() + "\n"
                + "Total de vacunas registradas: " + reporte.getTotalVacunas() + "\n"
                + "Familias cliente: " + controladorNinos.getTotalFamilias() + "\n"
                + "Niños en lista de espera: " + controladorNinos.getTotalListaEspera();

        registrarAccion("Servicio 7 - Reporte", mensaje);
        mostrarMensaje("Reporte", mensaje);
    }

    private void guardarDatos() {
        try {
            serializador.guardarTexto(ARCHIVO_TEXTO, crearResumenTexto());
            serializador.guardarTexto(ARCHIVO_CSV, crearResumenCSV());
            serializador.guardarTexto(ARCHIVO_JSON, crearResumenJSON());

            String mensaje = "Datos guardados correctamente\n"
                    + "- " + ARCHIVO_TEXTO + "\n"
                    + "- " + ARCHIVO_CSV + "\n"
                    + "- " + ARCHIVO_JSON;

            registrarAccion("Servicio 8 - Serialización", mensaje);
            mostrarMensaje("Guardar datos", mensaje);
        } catch (Exception error) {
            mostrarError("No se pudieron guardar los datos.");
        }
    }

    private void cargarDatos() {
        try {
            StringBuilder contenido = new StringBuilder();
            contenido.append("Carga de datos desde archivos\n\n");
            contenido.append(leerArchivoConTitulo("TXT", ARCHIVO_TEXTO));
            contenido.append(leerArchivoConTitulo("CSV", ARCHIVO_CSV));
            contenido.append(leerArchivoConTitulo("JSON", ARCHIVO_JSON));

            registrarAccion("Servicio 9 - Deserialización", contenido.toString());
            mostrarMensaje("Cargar datos", "Se cargó la información disponible en TXT, CSV y JSON.");
        } catch (Exception error) {
            mostrarError("No se pudieron cargar los datos.");
        }
    }

    private void cargarDatosDemo() {
        int consecutivo = controladorNinos.getTotalNinos() + 1;

        ninoRegistrado = controladorNinos.registrarNino(consecutivo, "Luciana Torres", 30, "RC-2026-" + consecutivo);
        padreRegistrado = controladorNinos.registrarPadre(consecutivo, "Camilo Torres", "Calle 10 # 5-20", "3001234567", 2600000);
        controladorNinos.asociarFamiliaCliente(siguienteIdFamilia++, ninoRegistrado, padreRegistrado);

        sucursalRegistrada = new Sucursal(consecutivo, "Sucursal Norte", "Usaquén", 3);
        controladorNinos.asignarCupoSucursal(ninoRegistrado, sucursalRegistrada);

        vacunaRegistrada = controladorVacunacion.registrarVacuna(consecutivo, "BCG", "Tuberculosis", true);
        carnetRegistrado = controladorVacunacion.crearCarnetVacunas(consecutivo, ninoRegistrado);
        Vacunacion vacunacion = controladorVacunacion.registrarVacunacion(consecutivo, ninoRegistrado, vacunaRegistrada, "26/05/2026", 0);
        controladorVacunacion.agregarVacunacionCarnet(carnetRegistrado, vacunacion);

        Cargo cargo = controladorEmpleados.registrarCargo(consecutivo, "Pediatra", "Control médico infantil");
        empleadoRegistrado = controladorEmpleados.registrarEmpleado(
                consecutivo,
                "Ana Gómez",
                "1012345678",
                "3104567890",
                4,
                true,
                cargo,
                sucursalRegistrada
        );

        actividadRegistrada = controladorActividades.registrarActividad(consecutivo, "Salida al parque", "Actividad recreativa", 40000);
        Recurso recurso = controladorActividades.registrarRecurso(consecutivo, "Balones", 5);
        controladorActividades.registrarParticipacion(consecutivo, ninoRegistrado, actividadRegistrada);
        AutorizacionPadre autorizacion = controladorActividades.registrarAutorizacion(consecutivo, padreRegistrado, actividadRegistrada, true);
        controladorActividades.calcularDescuentoAcompanamiento(actividadRegistrada, autorizacion);

        pagoRegistrado = controladorPagos.registrarPago(consecutivo, ninoRegistrado, padreRegistrado, "Pensión mensual");

        String mensaje = "Datos de demostración cargados\n"
                + "Niño: " + ninoRegistrado.getNombreCompleto() + "\n"
                + "Clasificación: " + ninoRegistrado.getClasificacion() + "\n"
                + "Sucursal: " + sucursalRegistrada.getNombreSucursal() + "\n"
                + "Vacuna: " + vacunaRegistrada.getNombreVacuna() + "\n"
                + "Empleado: " + empleadoRegistrado.getNombreCompleto() + "\n"
                + "Actividad: " + actividadRegistrada.getNombreActividad() + " con recurso " + recurso.getNombreRecurso() + "\n"
                + "Pago: " + formatoMoneda.format(pagoRegistrado.getValor());

        actualizarResumen();
        registrarAccion("Demostración rápida", mensaje);
    }

    private String leerArchivoConTitulo(String titulo, String archivo) {
        Path ruta = Path.of(archivo);
        if (!Files.exists(ruta)) {
            return "----- " + titulo + " -----\nArchivo no encontrado: " + archivo + "\n\n";
        }

        return "----- " + titulo + " -----\n"
                + deserializador.leerTexto(archivo)
                + "\n\n";
    }

    private String crearResumenTexto() {
        return "Resumen del sistema Guardería ADSw\n"
                + "Niño: " + texto(ninoRegistrado == null ? "" : ninoRegistrado.getNombreCompleto()) + "\n"
                + "Clasificación: " + texto(ninoRegistrado == null ? "" : ninoRegistrado.getClasificacion()) + "\n"
                + "Padre: " + texto(padreRegistrado == null ? "" : padreRegistrado.getNombreCompleto()) + "\n"
                + "Sucursal: " + texto(sucursalRegistrada == null ? "" : sucursalRegistrada.getNombreSucursal()) + "\n"
                + "Vacuna: " + texto(vacunaRegistrada == null ? "" : vacunaRegistrada.getNombreVacuna()) + "\n"
                + "Empleado: " + texto(empleadoRegistrado == null ? "" : empleadoRegistrado.getNombreCompleto()) + "\n"
                + "Actividad: " + texto(actividadRegistrada == null ? "" : actividadRegistrada.getNombreActividad()) + "\n"
                + "Pago: " + texto(pagoRegistrado == null ? "" : formatoMoneda.format(pagoRegistrado.getValor())) + "\n"
                + "Total niños: " + controladorNinos.getTotalNinos() + "\n"
                + "Total empleados: " + controladorEmpleados.getTotalEmpleados() + "\n"
                + "Total pagos: " + controladorPagos.getTotalPagos() + "\n"
                + "Total actividades: " + controladorActividades.getTotalActividades() + "\n"
                + "Total vacunas: " + controladorVacunacion.getTotalVacunas() + "\n";
    }

    private String crearResumenCSV() {
        StringBuilder csv = new StringBuilder("seccion,campo,valor\n");
        agregarCSV(csv, "nino", "nombre", ninoRegistrado == null ? "" : ninoRegistrado.getNombreCompleto());
        agregarCSV(csv, "nino", "clasificacion", ninoRegistrado == null ? "" : ninoRegistrado.getClasificacion());
        agregarCSV(csv, "padre", "nombre", padreRegistrado == null ? "" : padreRegistrado.getNombreCompleto());
        agregarCSV(csv, "sucursal", "nombre", sucursalRegistrada == null ? "" : sucursalRegistrada.getNombreSucursal());
        agregarCSV(csv, "vacunacion", "vacuna", vacunaRegistrada == null ? "" : vacunaRegistrada.getNombreVacuna());
        agregarCSV(csv, "empleado", "nombre", empleadoRegistrado == null ? "" : empleadoRegistrado.getNombreCompleto());
        agregarCSV(csv, "actividad", "nombre", actividadRegistrada == null ? "" : actividadRegistrada.getNombreActividad());
        agregarCSV(csv, "pago", "valor", pagoRegistrado == null ? "" : String.valueOf(pagoRegistrado.getValor()));
        agregarCSV(csv, "totales", "ninos", String.valueOf(controladorNinos.getTotalNinos()));
        agregarCSV(csv, "totales", "empleados", String.valueOf(controladorEmpleados.getTotalEmpleados()));
        agregarCSV(csv, "totales", "pagos", String.valueOf(controladorPagos.getTotalPagos()));
        agregarCSV(csv, "totales", "actividades", String.valueOf(controladorActividades.getTotalActividades()));
        agregarCSV(csv, "totales", "vacunas", String.valueOf(controladorVacunacion.getTotalVacunas()));
        return csv.toString();
    }

    private String crearResumenJSON() {
        return "{\n"
                + "  \"nino\": {\n"
                + "    \"nombre\": \"" + escaparJSON(ninoRegistrado == null ? "" : ninoRegistrado.getNombreCompleto()) + "\",\n"
                + "    \"clasificacion\": \"" + escaparJSON(ninoRegistrado == null ? "" : ninoRegistrado.getClasificacion()) + "\"\n"
                + "  },\n"
                + "  \"padre\": \"" + escaparJSON(padreRegistrado == null ? "" : padreRegistrado.getNombreCompleto()) + "\",\n"
                + "  \"sucursal\": \"" + escaparJSON(sucursalRegistrada == null ? "" : sucursalRegistrada.getNombreSucursal()) + "\",\n"
                + "  \"vacuna\": \"" + escaparJSON(vacunaRegistrada == null ? "" : vacunaRegistrada.getNombreVacuna()) + "\",\n"
                + "  \"empleado\": \"" + escaparJSON(empleadoRegistrado == null ? "" : empleadoRegistrado.getNombreCompleto()) + "\",\n"
                + "  \"actividad\": \"" + escaparJSON(actividadRegistrada == null ? "" : actividadRegistrada.getNombreActividad()) + "\",\n"
                + "  \"pago\": \"" + escaparJSON(pagoRegistrado == null ? "" : formatoMoneda.format(pagoRegistrado.getValor())) + "\",\n"
                + "  \"totales\": {\n"
                + "    \"ninos\": " + controladorNinos.getTotalNinos() + ",\n"
                + "    \"empleados\": " + controladorEmpleados.getTotalEmpleados() + ",\n"
                + "    \"pagos\": " + controladorPagos.getTotalPagos() + ",\n"
                + "    \"actividades\": " + controladorActividades.getTotalActividades() + ",\n"
                + "    \"vacunas\": " + controladorVacunacion.getTotalVacunas() + "\n"
                + "  }\n"
                + "}";
    }

    private void actualizarResumen() {
        if (lblNinos == null) {
            return;
        }

        lblNinos.setText(String.valueOf(controladorNinos.getTotalNinos()));
        lblEmpleados.setText(String.valueOf(controladorEmpleados.getTotalEmpleados()));
        lblPagos.setText(String.valueOf(controladorPagos.getTotalPagos()));
        lblActividades.setText(String.valueOf(controladorActividades.getTotalActividades()));
        lblVacunas.setText(String.valueOf(controladorVacunacion.getTotalVacunas()));
        lblListaEspera.setText(String.valueOf(controladorNinos.getTotalListaEspera()));
    }

    private void registrarAccion(String titulo, String mensaje) {
        if (areaResultados != null) {
            areaResultados.setText(titulo + "\n\n" + mensaje);
        }
    }

    private Stage crearVentana(String titulo, int ancho, int alto) {
        Stage ventana = new Stage();
        ventana.setTitle(titulo);
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.setWidth(ancho);
        ventana.setHeight(alto);
        return ventana;
    }

    private void mostrarFormulario(Stage ventana, GridPane formulario, Button botonAccion) {
        Label titulo = new Label(ventana.getTitle());
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");

        HBox acciones = new HBox(botonAccion);
        acciones.setAlignment(Pos.CENTER_RIGHT);

        VBox contenido = new VBox(18, titulo, formulario, acciones);
        contenido.setPadding(new Insets(22));
        contenido.setStyle("-fx-background-color: #f7faf7;");

        ScrollPane scroll = new ScrollPane(contenido);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: #f7faf7;");

        ventana.setScene(new Scene(scroll));
        ventana.show();
    }

    private GridPane crearGridFormulario() {
        GridPane formulario = new GridPane();
        formulario.setHgap(14);
        formulario.setVgap(12);
        formulario.setPadding(new Insets(18));
        formulario.setStyle(estiloTarjeta("#ffffff", "#dfe7df"));

        ColumnConstraints etiquetas = new ColumnConstraints();
        etiquetas.setMinWidth(145);
        etiquetas.setHalignment(HPos.RIGHT);

        ColumnConstraints campos = new ColumnConstraints();
        campos.setHgrow(Priority.ALWAYS);
        campos.setFillWidth(true);

        formulario.getColumnConstraints().addAll(etiquetas, campos);
        return formulario;
    }

    private void agregarCampo(GridPane formulario, String etiqueta, TextField campo, int fila) {
        agregarControl(formulario, etiqueta, campo, fila);
    }

    private void agregarControl(GridPane formulario, String etiqueta, javafx.scene.Node control, int fila) {
        Label label = new Label(etiqueta + ":");
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: #394150;");
        formulario.add(label, 0, fila);
        formulario.add(control, 1, fila);
        GridPane.setHgrow(control, Priority.ALWAYS);
    }

    private TextField crearCampo(String prompt) {
        TextField campo = new TextField();
        campo.setPromptText(prompt);
        campo.setMaxWidth(Double.MAX_VALUE);
        campo.setStyle("-fx-background-color: #fbfcfb; -fx-border-color: #cad6cc; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8;");
        return campo;
    }

    private Button crearBotonMenu(String texto) {
        Button boton = new Button(texto);
        boton.setMaxWidth(Double.MAX_VALUE);
        boton.setAlignment(Pos.CENTER_LEFT);
        boton.setPadding(new Insets(11, 14, 11, 14));
        boton.setStyle("-fx-background-color: #f6f8f6; -fx-text-fill: #1f2937; -fx-font-weight: bold; -fx-background-radius: 7; -fx-border-color: #dfe7df; -fx-border-radius: 7;");
        return boton;
    }

    private Button crearBotonPrimario(String texto) {
        Button boton = new Button(texto);
        boton.setPadding(new Insets(10, 18, 10, 18));
        boton.setStyle("-fx-background-color: #2f7d5c; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 7;");
        return boton;
    }

    private Button crearBotonSecundario(String texto) {
        Button boton = new Button(texto);
        boton.setPadding(new Insets(10, 16, 10, 16));
        boton.setStyle("-fx-background-color: #f0f5f1; -fx-text-fill: #2f5f48; -fx-font-weight: bold; -fx-background-radius: 7; -fx-border-color: #b7d0bf; -fx-border-radius: 7;");
        return boton;
    }

    private Label crearTituloSeccion(String texto) {
        Label label = new Label(texto);
        label.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #667085;");
        label.setPadding(new Insets(8, 0, 2, 0));
        return label;
    }

    private Label crearValorIndicador() {
        Label label = new Label("0");
        label.setMinWidth(80);
        return label;
    }

    private ColumnConstraints crearColumna() {
        ColumnConstraints columna = new ColumnConstraints();
        columna.setPercentWidth(33.33);
        columna.setHgrow(Priority.ALWAYS);
        return columna;
    }

    private String estiloTarjeta(String fondo, String borde) {
        return "-fx-background-color: " + fondo + ";"
                + "-fx-border-color: " + borde + ";"
                + "-fx-border-radius: 8;"
                + "-fx-background-radius: 8;"
                + "-fx-effect: dropshadow(gaussian, rgba(31,41,55,0.07), 10, 0, 0, 2);";
    }

    private String leerTexto(TextField campo, String nombreCampo) {
        String valor = campo.getText() == null ? "" : campo.getText().trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " es obligatorio.");
        }
        return valor;
    }

    private int leerEntero(TextField campo, String nombreCampo) {
        String valor = leerTexto(campo, nombreCampo);
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " debe ser un número entero.");
        }
    }

    private double leerDouble(TextField campo, String nombreCampo) {
        String valor = leerTexto(campo, nombreCampo).replace(",", ".");
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " debe ser numérico.");
        }
    }

    private void validarRango(int valor, int minimo, int maximo, String mensaje) {
        if (valor < minimo || valor > maximo) {
            throw new IllegalArgumentException(mensaje);
        }
    }

    private String textoBooleano(boolean valor) {
        return valor ? "Sí" : "No";
    }

    private String texto(String valor) {
        return valor == null ? "" : valor;
    }

    private void agregarCSV(StringBuilder csv, String seccion, String campo, String valor) {
        csv.append(escaparCSV(seccion))
                .append(',')
                .append(escaparCSV(campo))
                .append(',')
                .append(escaparCSV(valor))
                .append('\n');
    }

    private String escaparCSV(String valor) {
        String limpio = texto(valor);
        if (limpio.contains(",") || limpio.contains("\"") || limpio.contains("\n")) {
            return "\"" + limpio.replace("\"", "\"\"") + "\"";
        }
        return limpio;
    }

    private String escaparJSON(String valor) {
        return texto(valor)
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    private void mostrarMensaje(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(titulo);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText("No se pudo completar la acción");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
