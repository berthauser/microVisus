package controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javafx.util.Duration;
import jfxtras.styles.jmetro.FlatAlert;
import jfxtras.styles.jmetro.JMetro;
import jfxtras.styles.jmetro.Style;
import model.Articulo;
import model.Oferta;
import model.Configuracion;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import util.CalcularIVA;
import util.CalcularNeto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.json.simple.parser.ParseException;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXDatePicker;
import com.jfoenix.controls.JFXTextField;
import consumer.ConfiguracionAccess;
import consumer.PosAccess;
import feafip.ClassFactory;
import feafip.IBarcode;
import feafip.Iwsfev1;
import feafip.TipoComprobante;
import io.vertx.core.Future;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.print.Printer;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class Pos {
	@FXML
	private Label lblFecha;
	@FXML
	private Label lblHora;
	@FXML
	private Label lblUser;
	@FXML
	private Label lblImpresora;
	@FXML
	private Label lblAppServer;
	@FXML
	private Label lblAuthServer;
	@FXML
	private Label lblDbServer;
	@FXML
	private TextField txtCodigoBarra;
	@FXML
	private TextField edtTotal;
	@FXML
	private TextField edtCantidad;
	@FXML
	private TextField edtUnidad;
	@FXML
	private TextField edtSubTotalItem;
	@FXML
	private TableView<Articulo> tblItems;
	@FXML
	private TableColumn<Articulo, String> colLeyenda;
	@FXML
	private TableColumn<Articulo, Double> colCantidadComprada;
	@FXML
	private TableColumn<Articulo, String> colUnidad;
	@FXML
	private TableColumn<Articulo, Double> colSubTotal;
	@FXML
	private TableColumn<Articulo, String> colCodigoBarra;
	@FXML
	private TableColumn<Articulo, String> colTipoDecremento;
	@FXML
	private JFXComboBox<String> cmbTipoComprobante;
	@FXML
	private JFXTextField txtPuntoVenta;
	@FXML
	private JFXDatePicker dpFechaComprobante;

	@FXML
	private Label lblNroTicket;
	@FXML
	private Label lblTipoVenta;
	@FXML
	private JFXButton btnSalir;
	@FXML
	private ImageView imgSalir;
	@FXML
	private JFXButton btnDescuento;
	@FXML
	private ImageView imgDescuentos;
	@FXML
	private JFXButton btnVales;
	@FXML
	private ImageView imgVales;
	@FXML
	private JFXButton btnPorCaja;
	@FXML
	private ImageView imgBox;
	@FXML
	private JFXButton btnFacturar;
	@FXML
	private ImageView imgFacturar;
	@FXML
	private ImageView imgLogin;
	@FXML
	private JFXButton btnCancelarVenta;
	@FXML
	private ImageView imgCancelSale;
	@FXML
	private ImageView imgSecurity;
	@FXML
	private Label lblImporteNeto;
	@FXML
	private Label lblMontoDescuento;
	@FXML
	private Label lblDescuentoOfertas;
	@FXML
	private Label lblSubTotal;
	@FXML
	private Label lblMontoIva;
	@FXML
	private Label lblImporteBruto;
	@FXML
	private Label lblDescuento;
	@FXML
	private Label lblGranTotal;

	private double dragOffsetX = 0;
	private double dragOffsetY = 0;

	private ObservableList<String> comprobantes = FXCollections.observableArrayList("Factura C", "Factura B",
			"Nota de Crédito A", "Nota de Crédito B", "Nota de Crédito C", "Nota de Débito A", "Nota de Débito B",
			"Nota de Débito C");
//  11, 6, 3, 8, 13, 2, 7, 12 default 6

// URLs de autenticacion y negocio.
	private static final String PURLWSAA = "https://wsaa.afip.gov.ar/ws/services/LoginCms";
	private static final String PURLWSW = "https://servicios1.afip.gov.ar/wsfev1/service.asmx";

	private static final String HURLWSW = "https://wswhomo.afip.gov.ar/wsfev1/service.asmx";
	private static final String HURLWSAA = "https://wsaahomo.afip.gov.ar/ws/services/LoginCms";

//	DATA para AFIP
	Iwsfev1 wsfev1 = ClassFactory.createwsfev1();
	private TipoComprobante tipoComp; // Factura B(Ver excel referencias codigos AFIP)
	private String fechaComprobante;
	private String fechaVtoCAE;
	private Double nroComp;
	private Double totalBruto;
	private Double totalBrutoTicket;
	private Double totalDescuentoTicket;
	private Double totalTicket;
	private Double totalNeto;
	private Double totalIVA;
//	Fin DATA para AFIP

//  DATA configuracion
	private static String razonSocial;
	private static String nombreFantasia;
//	private static String email;
	private static String domicilioComercial;
//	private static String telefonoFijo;
//	private static String telefonoMovil;
	private static String localidad;
	private static String provincia;
	private static String codigoPostal;
	private static String situacionFiscal;
	private static String domicilioFiscal;
	private static Integer puntoVenta;
	private static String iibbConvMultilateral;
	private static String cuit; 
	private static LocalDate fechaIactividades;
	private static Boolean modoProduccion;
	private static Boolean modoFactura;
	private static String pathFacturasPDF;
	private static String certProduccion;
	private static String certHomologacion;
	private static String clavePrivada;
//	private static Double importeAfip;
//	Fin DATA configuracion

	private String pago = null;
	private String dto = null;

	Map<String, Object> parameters = new HashMap<String, Object>();
	private static DateTimeFormatter dtfAfip = DateTimeFormatter.ofPattern("yyyyMMdd");
	private ObservableList<Articulo> itemsArticulo = FXCollections.observableArrayList();
	private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd MM yyyy");
	private ObservableList<Configuracion> configuracionList = FXCollections.observableArrayList();
	private ArrayList<Oferta> Ofertas = new ArrayList<Oferta>();
	
//	private static final Logger logger = LogManager.getLogger(Pos.class);

	/**
	 * Initializes the controller class. This method is automatically called after
	 * the fxml file has been loaded.
	 * 
	 * @return
	 * @return
	 * @throws ParseException 
	 * @throws IOException 
	 */
	@FXML
	public void initialize() throws IOException, ParseException {
		
		LocalDate fecha = LocalDate.now();
		lblFecha.setText((dtf.format(fecha)));

		Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> {
			LocalTime currentTime = LocalTime.now();
			lblHora.setText(currentTime.getHour() + ":" + currentTime.getMinute() + ":" + currentTime.getSecond());
		}), new KeyFrame(Duration.seconds(1)));
		clock.setCycleCount(Animation.INDEFINITE);
		clock.play();

//        buscarImpresora("XP-58"); // mini-ticket
//		buscarImpresora("POS Printer 80250 Series");
		getDefaultPrinter();

		dpFechaComprobante.setValue(LocalDate.now());

		// Cargo las imágenes
		imgLogin.setImage(new Image("/resources/images/ic_person_white_48dp.png"));
		imgLogin.setSmooth(true);
		imgLogin.setPreserveRatio(true);

		imgSecurity.setImage(new Image("/resources/images/iconfinder_unlock__security__safety__key_2537323.png"));
		imgSecurity.setSmooth(true);
		imgSecurity.setPreserveRatio(true);

		imgDescuentos.setImage(new Image("/resources/images/price_tag.png"));
		imgDescuentos.setSmooth(true);
		imgDescuentos.setPreserveRatio(true);

		imgBox.setImage(new Image("/resources/images/Box-icon.png"));
		imgBox.setSmooth(true);
		imgBox.setPreserveRatio(true);

		imgSalir.setImage(new Image("/resources/images/icons8-esc-48.png"));
		imgSalir.setSmooth(true);
		imgSalir.setPreserveRatio(true);

		imgCancelSale.setImage(new Image("/resources/images/cancel-sale.png"));
		imgCancelSale.setSmooth(true);
		imgCancelSale.setPreserveRatio(true);

		imgVales.setImage(new Image("/resources/images/efectivo.png"));
		imgVales.setSmooth(true);
		imgVales.setPreserveRatio(true);

		imgFacturar.setImage(new Image("/resources/images/cash-register.png"));
		imgFacturar.setSmooth(true);
		imgFacturar.setPreserveRatio(true);

		tblItems.setPlaceholder(new Label("Sin datos visibles"));

		inicializarTabla();

		getConfiguracion();
		
		/**
		 * Inicio con valores por defecto 
		 */
		fechaComprobante = dpFechaComprobante.getValue().format(dtfAfip);
		tipoComp = TipoComprobante.tcFacturaB; 

		tblItems.setItems(itemsArticulo);

		tblItems.setOnKeyPressed(event -> {
			if (tblItems.getSelectionModel().getSelectedItem() != null) {
				if (event.getCode().equals(KeyCode.DELETE)) {
					tblItems.getItems().remove(tblItems.getSelectionModel().getSelectedItem());
					calcularVenta();
				}
			}
		});

		btnFacturar.disableProperty().bind(Bindings.isEmpty((tblItems.getItems())));

		cmbTipoComprobante.setItems(comprobantes);

		cmbTipoComprobante.setValue("Factura B");

		cmbTipoComprobante.setOnAction(e -> {
			switch (cmbTipoComprobante.getValue()) {
			case "Factura C":
				tipoComp = TipoComprobante.tcFacturaC;
				break;
			case "Factura B":
				tipoComp = TipoComprobante.tcFacturaB;
				break;
			case "Nota de Crédito A":
				tipoComp = TipoComprobante.tcNotaCreditoA;
				break;
			case "Nota de Crédito B":
				tipoComp = TipoComprobante.tcNotaCreditoB;
				break;
			case "Nota de Crédito C":
				tipoComp = TipoComprobante.tcNotaCreditoC;
				break;
			case "Nota de Débito A":
				tipoComp = TipoComprobante.tcNotaDebitoA;
				break;
			case "Nota de Débito B":
				tipoComp = TipoComprobante.tcNotaDebitoB;
				break;
			case "Nota de Débito C":
				tipoComp = TipoComprobante.tcNotaDebitoC;
				break;
			default:
				tipoComp = TipoComprobante.tcFacturaB;
			}
		});

		dpFechaComprobante.setOnAction(e -> {
			fechaComprobante = dpFechaComprobante.getValue().toString();
		});
		
//		Platform.runLater(() -> {
//			txtPuntoVenta.setText(String.valueOf(puntoVenta));
//		});

		txtCodigoBarra.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				String tipoProducto = txtCodigoBarra.getText().substring(0, 2); // event.getText().substring(0,2);
				try {
					validarArticulo(tipoProducto);
				} catch (IOException | ParseException e1) {
					e1.printStackTrace();
				}
				txtCodigoBarra.clear();
				txtCodigoBarra.requestFocus();
			}
		});

		btnDescuento.setOnAction(e -> {
			try {
				FXMLLoader loader = new FXMLLoader();
				Parent root = (Parent) loader.load(getClass().getResourceAsStream("/resources/fxml/descuentos.fxml"));

				Stage stage = new Stage();
				stage.initStyle(StageStyle.UNDECORATED);
				stage.initModality(Modality.APPLICATION_MODAL);
				final Scene scene = new Scene(root);

				scene.getStylesheets().add("/resources/styles/style.css");

				scene.setOnMousePressed(e1 -> {
					dragOffsetX = e1.getSceneX();
					dragOffsetY = e1.getSceneY();
				});

				scene.setOnMouseDragged(e1 -> {
					stage.setX(e1.getScreenX() - dragOffsetX);
					stage.setY(e1.getScreenY() - dragOffsetY);
				});

				stage.addEventHandler(KeyEvent.KEY_PRESSED, (KeyEvent event) -> {
					if (KeyCode.ESCAPE == event.getCode()) {
						stage.close();
					}
				});

				stage.setScene(scene);
				stage.centerOnScreen();

				// Obtengo el controlador
				Descuentos descuento = loader.getController();
				descuento.setDialogStage(stage);

				stage.showAndWait();

				if (descuento.dev[0].equals("TRUE")) {
					dto = descuento.dev[1];
					lblDescuento.setText("Descuento (% " + dto + ")");
					calcularVenta();
				}
				txtCodigoBarra.requestFocus();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		});

		btnCancelarVenta.setOnAction(evnt -> {
			limpiarAtributos();
		});

		btnSalir.setOnAction(event -> {
			Platform.exit();
			System.exit(0);
		});

		btnFacturar.setOnAction(event -> {
			showFormaDePago();
		});

		Platform.runLater(() -> {
			txtCodigoBarra.requestFocus();
		});
	}

	private void getConfiguracion() throws IOException, ParseException {

		Future<ObservableList<Configuracion>> lista = ConfiguracionAccess.getConfiguracion();

		lista.onComplete(ar -> {

			if (ar.succeeded()) {
				Platform.runLater(new Runnable() {
					@Override
					public void run() {
						if (!(lista.result().isEmpty())) {
							configuracionList = lista.result();
							razonSocial = configuracionList.get(0).getRazon_social();
							nombreFantasia = configuracionList.get(0).getNombre_fantasia();
//							email = configuracionList.get(0).getEmail();
							domicilioComercial = configuracionList.get(0).getDomicilio_comercial();
//							telefonoFijo = configuracionList.get(0).getTelefono_fijo();
//							telefonoMovil = configuracionList.get(0).getTelefono_movil();
							localidad = configuracionList.get(0).getLocalidad();
							provincia = configuracionList.get(0).getProvincia();
							codigoPostal = configuracionList.get(0).getCodigo_postal();
							situacionFiscal = configuracionList.get(0).getSituacion_fiscal();
							domicilioFiscal = configuracionList.get(0).getDomicilio_fiscal();
							puntoVenta = Integer.valueOf(configuracionList.get(0).getPunto_venta());
							iibbConvMultilateral = configuracionList.get(0).getIibb_convmultilateral();
							cuit = configuracionList.get(0).getCuit();
							fechaIactividades = configuracionList.get(0).getFecha_iactividades();

							if (configuracionList.get(0).isModo_produccion()) {
								modoProduccion = true; // PRODUCCIÓN
							} else {
								modoProduccion = false; // HOMOLOGACIÓN
							}

							if (configuracionList.get(0).isModo_factura()) {
								modoFactura = true; // IMPRIMO FACTURAS
							} else {
								modoFactura = false; // IMPRIMO TICKETS
							}

							pathFacturasPDF = configuracionList.get(0).getPath_facturaspdf();
							certProduccion = configuracionList.get(0).getPath_certproduccion();
							certHomologacion = configuracionList.get(0).getPath_certhomologacion();
							clavePrivada = configuracionList.get(0).getPath_claveprivada();
//							importeAfip = configuracionList.get(0).getImporte_afip();
							/**
							 * Esta asignación va acá por un tema de hilos de ejecución
							 */
							txtPuntoVenta.setText(String.valueOf(puntoVenta));
						} else {
							JMetro jm = new JMetro(Style.DARK);
							FlatAlert alert = new FlatAlert(Alert.AlertType.INFORMATION);
							alert.setHeaderText("Imposible Continuar");
							alert.setContentText("Configurar datos iniciales en Visus Central");
							jm.setScene(alert.getDialogPane().getScene());

							Optional<ButtonType> result = alert.showAndWait();

							if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
								Platform.exit();
								System.exit(0);
							}
						}
					} // run
				}); // runnable
			}
		});
	}

	private void limpiarAtributos() {
		tblItems.getItems().clear();
		lblImporteBruto.setText(null);
		lblMontoDescuento.setText(null);
		lblSubTotal.setText(null);
		lblMontoIva.setText(null);
		lblImporteNeto.setText(null);
		lblDescuento.setText("Descuento (%)");
		lblGranTotal.setText(null);
		txtCodigoBarra.requestFocus();
	}

	private void showFormaDePago() {
		try {
			FXMLLoader loader = new FXMLLoader();
			Parent root = (Parent) loader.load(getClass().getResourceAsStream("/resources/fxml/formaPago.fxml"));

			Stage stage = new Stage();
			stage.initStyle(StageStyle.UNDECORATED);
			stage.initModality(Modality.APPLICATION_MODAL);
			final Scene scene = new Scene(root);

			scene.getStylesheets().add("/resources/styles/style.css");

			scene.setOnMousePressed(e1 -> {
				dragOffsetX = e1.getSceneX();
				dragOffsetY = e1.getSceneY();
			});

			scene.setOnMouseDragged(e1 -> {
				stage.setX(e1.getScreenX() - dragOffsetX);
				stage.setY(e1.getScreenY() - dragOffsetY);
			});

			stage.addEventHandler(KeyEvent.KEY_PRESSED, (KeyEvent evnt) -> {
				if (KeyCode.ESCAPE == evnt.getCode()) {
					stage.close();
				}
			});

			stage.setScene(scene);
			stage.centerOnScreen();

			// Obtengo el controlador
			FormaPago formaPago = loader.getController();
			formaPago.setDialogStage(stage);

			stage.showAndWait();

			if (formaPago.dev[0].equals("TRUE")) {
				pago = formaPago.dev[1];
				obtenerCAE();
			}

		} catch (Exception e2) {
			e2.printStackTrace();
		}
	}

	private void obtenerCAE() throws JRException {
		wsfev1.cuit(Long.valueOf(cuit)); // CUIT del emisor
		String key = clavePrivada;
		
		if (modoProduccion) { // true - PRODUCCION

			String crt = certProduccion;

			wsfev1.url(PURLWSW);
			if (wsfev1.login(crt, key, PURLWSAA)) {

				if (!wsfev1.sfRecuperaLastCMP(puntoVenta, tipoComp.comEnumValue())) {
					JMetro jm = new JMetro(Style.DARK);
					FlatAlert alert = new FlatAlert(Alert.AlertType.ERROR);
					alert.setHeaderText("Error en Comprobantes");
					alert.setContentText("Error de AFIP - " + wsfev1.errorDesc());
					jm.setScene(alert.getDialogPane().getScene());

					Optional<ButtonType> result = alert.showAndWait();

					if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
						btnFacturar.requestFocus();
					}
				} else {
					nroComp = wsfev1.sfLastCMP() + 1;
					wsfev1.reset();

					calcularVenta();

					/**
					 * Parametros 
					 * Concepto (Entero): Concepto facturado. Si es producto o servicio.
					 * (1=Producto / 2=Servicio / 3=Productos y Servicios) 
					 * Tipo de doc del cliente
					 * (80=Cuit / 96=DNI) 
					 * Número de documento. Debe coincidir según el tipo definido en el parámetro anterior.
					 * Nro de Comprobante a autorizar (Desde) Nro de Comprobante a autorizar (Hasta)
					 * Fecha del comprobante (aaaammdd) 
					 * Importe total bruto (Flotante) Importe total de servicios (solo requerido si concepto es servicio).
					 * Neto gravado. Monto exento. 
					 * Fecha de servicio desde (solo requerido si concepto es servicio) 
					 * Fecha de servicio hasta (solo requerido si concepto es servicio)
					 * Fecha de vencimiento del pago (solo requerido si concepto es servicio) 
					 * Id de moneda. 
					 * Cotización de la moneda.
					 */

//					wsfev1.agregaFactura(1, 80, 20174120189.0, nroComp, nroComp, fechaComprobante, 121, 0, 100, 0, "", "", "", "PES", 1);
					wsfev1.agregaFactura(1, 99, 0.0, nroComp, nroComp, fechaComprobante, totalBruto, 0, totalNeto, 0,
							"", "", "", "PES", 1);
					wsfev1.agregaIVA(5, totalNeto, totalIVA); // Ver Excel de referencias de codigos AFIP
					if (!wsfev1.autorizar(puntoVenta, tipoComp.comEnumValue())) {
						JMetro jm = new JMetro(Style.DARK);
						FlatAlert alert = new FlatAlert(Alert.AlertType.ERROR);
						alert.setHeaderText("Error en Comprobantes");
						alert.setContentText("Error de AFIP - " + wsfev1.errorDesc());
						jm.setScene(alert.getDialogPane().getScene());

						Optional<ButtonType> result = alert.showAndWait();

						if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
							btnFacturar.requestFocus();
						}
					} else {
						if (wsfev1.sfResultado(0).equals("A")) {
							// System.out.println("Se ha instalado correctamente FEAFIP. CAE y Vencimiento:
							// " + wsfev1.sfcae(0) + " " + wsfev1.sfVencimiento(0));
							if (modoFactura) {
								imprimirFactura(nroComp);
							} else {
								imprimirTicket(nroComp);
							}
							limpiarAtributos();
						} else {
							JMetro jm = new JMetro(Style.DARK);
							FlatAlert alert = new FlatAlert(Alert.AlertType.ERROR);
							alert.setHeaderText("Error en Comprobantes");
							alert.setContentText("Error de AFIP - " + wsfev1.errorDesc());
							jm.setScene(alert.getDialogPane().getScene());

							Optional<ButtonType> result = alert.showAndWait();

							if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
								btnFacturar.requestFocus();
							}
						}
					}
				}
			}
		} else { // false - HOMOLOGACIÓN
			String crt = certHomologacion;
			
			wsfev1.url(HURLWSW);
			if (wsfev1.login(crt, key, HURLWSAA)) {

				if (!wsfev1.sfRecuperaLastCMP(puntoVenta, tipoComp.comEnumValue())) {
					JMetro jm = new JMetro(Style.DARK);
					FlatAlert alert = new FlatAlert(Alert.AlertType.ERROR);
					alert.setHeaderText("Error en Comprobantes");
					alert.setContentText("Error de AFIP - " + wsfev1.errorDesc());
					jm.setScene(alert.getDialogPane().getScene());

					Optional<ButtonType> result = alert.showAndWait();

					if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
						btnFacturar.requestFocus();
					}
				} else {
					nroComp = wsfev1.sfLastCMP() + 1;
					wsfev1.reset();

					calcularVenta();
					
					/**
					 * Parametros 
					 * Concepto (Entero): Concepto facturado. Si es producto o servicio.
					 * (1=Producto / 2=Servicio / 3=Productos y Servicios) 
					 * Tipo de doc del cliente
					 * (80=Cuit / 96=DNI) 
					 * Número de documento. Debe coincidir según el tipo definido en el parámetro anterior.
					 * Nro de Comprobante a autorizar (Desde) Nro de Comprobante a autorizar (Hasta)
					 * Fecha del comprobante (aaaammdd) 
					 * Importe total bruto (Flotante) Importe total de servicios (solo requerido si concepto es servicio).
					 * Neto gravado. Monto exento. 
					 * Fecha de servicio desde (solo requerido si concepto es servicio) 
					 * Fecha de servicio hasta (solo requerido si concepto es servicio)
					 * Fecha de vencimiento del pago (solo requerido si concepto es servicio) 
					 * Id de moneda. 
					 * Cotización de la moneda.
					 */

//					wsfev1.agregaFactura(1, 80, 20174120189.0, nroComp, nroComp, fechaComprobante, 121, 0, 100, 0, "", "", "", "PES", 1);
					wsfev1.agregaFactura(1, 99, 0.0, nroComp, nroComp, fechaComprobante, totalBruto, 0, totalNeto, 0,
							"", "", "", "PES", 1);
//					wsfev1.agregaIVA(5, 100, 21); // Ver Tabla de referencias de códigos AFIP
					wsfev1.agregaIVA(5, totalNeto, totalIVA); // Ver Tabla de referencias de códigos AFIP
					if (!wsfev1.autorizar(puntoVenta, tipoComp.comEnumValue())) {
						JMetro jm = new JMetro(Style.DARK);
						FlatAlert alert = new FlatAlert(Alert.AlertType.ERROR);
						alert.setHeaderText("Error en Comprobantes");
						alert.setContentText("Error de AFIP - " + wsfev1.errorDesc());
						jm.setScene(alert.getDialogPane().getScene());

						Optional<ButtonType> result = alert.showAndWait();

						if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
							btnFacturar.requestFocus();
						}
					} else {
						if (wsfev1.sfResultado(0).equals("A")) {
//							System.out.println("Se ha instalado correctamente FEAFIP. CAE y Vencimiento: " + wsfev1.sfcae(0) + " " + wsfev1.sfVencimiento(0));
							if (modoFactura) {
								imprimirFactura(nroComp);
							} else {
								imprimirTicket(nroComp);
							}
							limpiarAtributos();
						} else {
							JMetro jm = new JMetro(Style.DARK);
							FlatAlert alert = new FlatAlert(Alert.AlertType.ERROR);
							alert.setHeaderText("Error en Comprobantes");
							alert.setContentText("Error de AFIP - " + wsfev1.autorizarRespuestaObs(0));
							jm.setScene(alert.getDialogPane().getScene());

							Optional<ButtonType> result = alert.showAndWait();

							if ((result.isPresent()) && (result.get() == ButtonType.OK)) {
								btnFacturar.requestFocus();
							}
						}
					}
				}
			} // else del Login
		}
	};

	private void imprimirFactura(Double nroComprobante) throws JRException {
		fechaVtoCAE = wsfev1.sfVencimiento(0).substring(6, 8) + '/' + wsfev1.sfVencimiento(0).substring(4, 6) + '/'
				+ wsfev1.sfVencimiento(0).substring(0, 4);

		String pathPDF = pathFacturasPDF;
		
		String exportFile = pathPDF + "\\pdf\\" + tipoComp + nroComprobante.toString() + '-' + wsfev1.sfcae(0) + ".pdf";
		
		// Convierto itemsArticulo a JRBeanCollectionDataSource
		JRBeanCollectionDataSource itemsJRBean = new JRBeanCollectionDataSource(itemsArticulo);

		// Seteo el número de copias
		List<Integer> copias = Arrays.asList(1, 2, 3);

		copias.stream().forEach(i -> {
			switch (i.intValue()) {
			case 1: {
				parameters.put("copias", "ORIGINAL");
				break;
			}
			case 2: {
				parameters.put("copias", "DUPLICADO");
				break;
			}
			case 3: {
				parameters.put("copias", "TRIPLICADO");
				break;
			}
			} // end switch

			try {
				setearParametrosImprimir(itemsJRBean, nroComprobante, exportFile);
			} catch (JRException e) {
				e.printStackTrace();
			}
		}); // end stream
	}

	private void imprimirTicket(Double nroComprobante) {
		fechaVtoCAE = wsfev1.sfVencimiento(0).substring(6, 8) + '/' + wsfev1.sfVencimiento(0).substring(4, 6) + '/'
				+ wsfev1.sfVencimiento(0).substring(0, 4);

		String pathPDF = pathFacturasPDF;

		String exportFile = pathPDF + "\\pdf\\" + tipoComp + nroComprobante.toString() + '-' + wsfev1.sfcae(0) + ".pdf";

		IBarcode barcode = ClassFactory.createBarcode();
		
		try {
			barcode.generarCodigo(Double.valueOf(cuit), tipoComp.comEnumValue(), puntoVenta, wsfev1.sfcae(0),
					wsfev1.sfVencimiento(0), exportFile);
//			System.out.println("Código de Barra generado con éxito");
		} catch (Exception e) {
//			System.out.println(e.getMessage());
		}

		// Convierto itemsArticulo a JRBeanCollectionDataSource
		JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(itemsArticulo);

		try {
			setearParametrosImprimir(ds, nroComprobante, exportFile);
		} catch (JRException e) {
			e.printStackTrace();
		}
	}

	private void setearParametrosImprimir(JRBeanCollectionDataSource itemsBean, Double nroComprobante,
			String exportFile) throws JRException {
		
		if (modoProduccion) { // true - PRODUCCIÓN 
			parameters.put("sinValor", null);
		} else {
			parameters.put("sinValor", "SIN VALOR FISCAL - HOMOLOGACIÓN");
		}

		if (modoFactura) { // true - IMPRIME FACTURAS
			// Datos del emisor
			parameters.put("razonSocialMAY", nombreFantasia.toUpperCase());
			parameters.put("puntoVenta", String.valueOf(puntoVenta));
			parameters.put("nroComprobante", nroComprobante.toString());
			parameters.put("fechaEmision", fechaComprobante);
			parameters.put("razonSocialEmisor", razonSocial);
			parameters.put("cuitEmisor", cuit);
			parameters.put("domicilioEmisor", domicilioFiscal);
			parameters.put("ingBrutosEmisor", iibbConvMultilateral);
			parameters.put("condicionIVAEmisor", situacionFiscal);
			parameters.put("fechaInicioActividades", fechaIactividades.toString());
			
			parameters.put("condicionVenta", pago); // viene del fxml formaPago
			
			// Si es un Servicio o Producto y Servicio. Sólo Productos en este POS
			parameters.put("fechaDesde", null);
			parameters.put("fechaHasta", null);
			parameters.put("fechaVtoPago", null);
			
			// Items
			parameters.put("ItemsDataSource", itemsBean);
			
			// Totales
			parameters.put("subtotal", lblImporteBruto.getText());
			parameters.put("total", lblGranTotal.getText());
			
			// Datos del CAE
			parameters.put("cae", wsfev1.sfcae(0));
			parameters.put("fechaVtoCae", fechaVtoCAE);
			
			parameters.put("importeBruto", lblImporteNeto.getText());
			
//		if (dto != null && !dto.isEmpty()) {
//			parameters.put("dto", "(% " + dto + ")");
//			parameters.put("importeDescuento", txtBonificacion.getText());
//		} else {
//			parameters.put("dto", "");
//			parameters.put("importeDescuento", "");
//		}
			
			
			
			
//			JasperPrint print = JasperFillManager.fillReport(Pos.class.getResourceAsStream("/reports/rptFactura.jasper"),
//					parameters, itemsBean);
			
			JasperPrint print = JasperFillManager.fillReport(Pos.class.getResourceAsStream("/resources/reports/rptFactura.jasper"),
					parameters, new JREmptyDataSource());
			
			JasperPrintManager.printReport(print, false);
			JasperExportManager.exportReportToPdfFile(print, exportFile);
//			JasperViewer.viewReport(print);
			
			//actualizarStock();
			//actualizarVentas();
		} else { // false - IMPRIME TICKETS
			// Datos del emisor
			parameters.put("nombreFantasia", nombreFantasia);
			parameters.put("razonSocialEmisor", razonSocial);
			parameters.put("cuitEmisor", cuit);
			parameters.put("iibbEmisor", iibbConvMultilateral);
			parameters.put("domicilioComercial", domicilioComercial);
			parameters.put("localidadEmisor", "(" + codigoPostal + ")" + " " +  localidad + " - " + provincia);
			parameters.put("inicioActividades", fechaIactividades.toString());
			parameters.put("situacionFiscalEmisor", situacionFiscal);
			//Datos del comprobante
			parameters.put("nroFactura", nroComprobante.toString());
			parameters.put("puntoVenta", String.valueOf(puntoVenta));
			parameters.put("Fecha", fechaComprobante);
			parameters.put("Hora", lblHora.getText());
			parameters.put("tipoResponsable", "A CONSUMIDOR FINAL");
			parameters.put("dni", "99999999");
			parameters.put("direccion", "NO CORRESPONDE");
			
			try {
				parameters.put("barcodeCAE", new FileInputStream(exportFile));
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}

//			itemsArticulo.forEach(item -> { 
//				parameters.put("cantPrecio", String.format("%.2f",item.getCantidad_comprada()) + " / " + String.format("%.2f", item.getSubTotal()));
//				parameters.put("alicuotaIva", "(% 21)");
//				parameters.put("descripcion", item.getLeyenda());
//				parameters.put("importe", String.format("%.2f", item.getSubTotal()));
//			});
			
			// Items
			parameters.put("ItemsDataSource", itemsBean);
			
			// Datos del CAE
			parameters.put("cae", wsfev1.sfcae(0));
			parameters.put("fechaVtoCae", fechaVtoCAE);

			if (dto != null && !dto.isEmpty()) {
				parameters.put("importeBruto", totalBrutoTicket.toString());
				parameters.put("dto", "(% " + dto + ")");
				parameters.put("importeDescuento", totalDescuentoTicket.toString());
				parameters.put("importeTotal", totalTicket.toString());
			} else {
				parameters.put("importeBruto", totalBruto.toString());
				parameters.put("dto", "");
				parameters.put("importeDescuento", "");
				parameters.put("importeTotal", lblImporteBruto.getText());
			}

			parameters.put("formaPago", pago);

//			JasperPrint print = JasperFillManager.fillReport(Pos.class.getResourceAsStream("/reports/ticket80.jasper"),
//					parameters, itemsBean);
			
			JasperPrint print = JasperFillManager.fillReport(Pos.class.getResourceAsStream("/resources/reports/ticket80.jasper"),
					parameters, new JREmptyDataSource());
			
			JasperPrintManager.printReport(print, false);
			JasperExportManager.exportReportToPdfFile(print, exportFile);
//			JasperViewer.viewReport(print);
			
			//actualizarStock();
			//actualizarVentas();
		}
	}
	
//	private void buscarImpresora(String impresora) {
//		PrintService[] printServices = PrintServiceLookup.lookupPrintServices(null, null);
//		for (PrintService printService : printServices) {
//			if (printService.getName().trim().equals(impresora)) {
//				String message = "ENCONTRADA IMPRESORA " + printService.getName();
//				lblImpresora.setText(message);
//			} else {
//				String message = "SIN IMPRESORA " + impresora;
//				lblImpresora.setText(message);
//			}
//		}
//	}
	
	private void getDefaultPrinter() {
		Printer defaultPrinter = Printer.getDefaultPrinter();
		if (defaultPrinter != null) {
			String message = "ENCONTRADA IMPRESORA " + defaultPrinter.getName();
			lblImpresora.setText(message);
		} else {
			String message = "SIN IMPRESORA CONECTADA";
			lblImpresora.setText(message);
		}
	}
	
	private void inicializarTabla() {
		colLeyenda.setCellValueFactory(new PropertyValueFactory<Articulo, String>("leyenda"));
		colCantidadComprada.setCellValueFactory(new PropertyValueFactory<Articulo, Double>("cantidad_comprada"));
		colUnidad.setCellValueFactory(new PropertyValueFactory<Articulo, String>("unidad"));
		colSubTotal.setCellValueFactory(new PropertyValueFactory<Articulo, Double>("subTotal"));
		colCodigoBarra.setCellValueFactory(new PropertyValueFactory<Articulo, String>("codigobarra"));
		colTipoDecremento.setCellValueFactory(new PropertyValueFactory<Articulo, String>("tipo_decremento"));
		colSubTotal.setStyle("-fx-alignment: CENTER-RIGHT;");
		colCantidadComprada.setStyle("-fx-alignment: CENTER;");
		colUnidad.setStyle("-fx-alignment: CENTER;");
	}

	private void validarArticulo(String tipoProducto) throws FileNotFoundException, IOException, ParseException {

		switch (tipoProducto) {

		case "20": // Producto por peso. Estos códigos salen por balanza
			Integer c = Integer.parseInt((txtCodigoBarra.getText().substring(7, 12)).replaceFirst("^0+(?!$)", ""));
			Double cantKilos20 = c * 0.001; // convierto a kilos
			
			Future<Articulo> dataArticulo20 = PosAccess.getCodigoBarra20(cantKilos20, cantKilos20,
					txtCodigoBarra.getText().substring(0, 6));

			dataArticulo20.onComplete(itemArticulo20 -> {
				Platform.runLater(() -> {
					itemsArticulo.add(itemArticulo20.result());
					calcularVenta();
				});
			});
			break;

		case "77": // cualquier otro producto (pieza entera y/o vendida por unidad)
			if (!btnPorCaja.isDisable()) { // Venta por unidad
				Future<Articulo> dataArticulo77 = PosAccess.getBC77Unidad(txtCodigoBarra.getText());

				dataArticulo77.onComplete(itemArticulo77 -> {
					Platform.runLater(() -> {
						itemsArticulo.add(itemArticulo77.result());
						calcularVenta();
					});
				});
			} else { // Producto por bulto
				Future<Articulo> dataArticulo77 = PosAccess.getBC77Bulto(txtCodigoBarra.getText());

				dataArticulo77.onComplete(itemArticulo77 -> {
					Platform.runLater(() -> {
						itemsArticulo.add(itemArticulo77.result());
						calcularVenta();
					});
				});
			}
			break;
		} // switch
	}

	private void calcularVenta() {
//		Double precioTotal = itemsArticulo.stream().mapToDouble(o -> o.getSubTotal()).sum();
		totalBruto = itemsArticulo.stream().mapToDouble(o -> o.getSubTotal()).sum();
		totalBrutoTicket = totalBruto;
		
		CalcularNeto calcularNeto = new CalcularNeto(totalBruto, 21.0);
		Future<Double> netoCalculado = calcularNeto.calcular_neto();
		
		BigDecimal netoFinalTicket = new BigDecimal(totalBrutoTicket);
		BigDecimal netoFinal = new BigDecimal(netoCalculado.result()).setScale(2, RoundingMode.DOWN);
		BigDecimal bruto = new BigDecimal(totalBruto.toString());

		if (dto != null && !dto.isEmpty()) {
			Double descuento = Double.parseDouble(dto);
			BigDecimal dto = new BigDecimal(descuento);

			BigDecimal montoDescuentoTicket = netoFinalTicket.multiply(dto).divide(new BigDecimal(100));
			BigDecimal netoConDescuentoTicket = netoFinalTicket.subtract(montoDescuentoTicket);
			
			BigDecimal montoDescuento = netoFinal.multiply(dto).divide(new BigDecimal(100));
			BigDecimal netoConDescuento = netoFinal.subtract(montoDescuento);

			// calculo el IVA con el monto con descuento
			CalcularIVA calcularIVA = new CalcularIVA(netoConDescuento.doubleValue());
			Future<Double> montoIva = calcularIVA.calcular_iva();
			BigDecimal montoIVA = new BigDecimal(montoIva.result()).setScale(2, RoundingMode.DOWN);

			BigDecimal brutoConDescuento = netoConDescuento.add(montoIVA);

			lblImporteNeto.setText(netoFinal.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblMontoDescuento.setText(montoDescuento.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblSubTotal.setText(netoConDescuento.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblMontoIva.setText(montoIVA.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblImporteBruto.setText(brutoConDescuento.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			
			lblGranTotal.setText(String.format("%.2f", brutoConDescuento));
			totalNeto = netoConDescuento.setScale(2, RoundingMode.DOWN).doubleValue();
			totalIVA = montoIVA.setScale(2, RoundingMode.DOWN).doubleValue();
			totalBruto = brutoConDescuento.doubleValue();
			totalDescuentoTicket = montoDescuentoTicket.setScale(2, RoundingMode.DOWN).doubleValue();
			totalTicket = netoConDescuentoTicket.setScale(2, RoundingMode.DOWN).doubleValue();
		} else { // SIN DESCUENTOS
			
			CalcularIVA calcularIva = new CalcularIVA(netoFinal.doubleValue());

			Future<Double> montoIva = calcularIva.calcular_iva();
			BigDecimal montoIVA = new BigDecimal(montoIva.result()).setScale(2, RoundingMode.DOWN);
			
			lblImporteNeto.setText(netoFinal.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblSubTotal.setText(netoFinal.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblMontoIva.setText(montoIVA.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblImporteBruto.setText(bruto.setScale(2, RoundingMode.HALF_EVEN).toPlainString());
			lblGranTotal.setText(String.format("%.2f", totalBruto));
			totalNeto = netoFinal.doubleValue();
			totalIVA = montoIVA.doubleValue();
		}
	}

//	private void actualizarStock() {
//		itemsArticulo.forEach(item -> {
//			switch (item.getTipo_Decremento()) {
//
//			case "Cantidad": // Producto por peso. Estos códigos salen por balanza
//				PosAccess.updateCantidad(item.getCantidad_comprada(), item.getCantidad_comprada(),
//						item.getValor_umedida(), item.getPlu());
//				break;
//
//			case "Existencia": // cualquier otro producto (pieza entera y/o vendida por unidad)
//				PosAccess.updateExistencia(item.getCantidad_comprada(), item.getCantidad_comprada(), item.getPlu());
//				break;
//			} // switch
//		}); // for each
////		actualizarVentas();
//	}

//	private void actualizarVentas() {
//
//		Future<Integer> idventa = PosAccess.insertVenta(6, pago, 99999999, "Cliente", 99999999, "Vendedor", 1, null,
//				LocalDate.parse(fechaComprobante), 6, nroComp.intValue(), wsfev1.sfcae(0), LocalDate.parse(fechaVtoCAE),
//				"Consumidor Final", "Consumidor Final", null, null, null, null, null, null, "Pagada");
//
//		itemsArticulo.forEach(item -> {
//
////			PosAccess.insertVentaItems(
////					 idventa, item.idarticulo, item.cantidad, item.precio_unitario, item.descuento_articulo, item.saldo_articulo);
////		
//		}); // for each
//
//	}

}