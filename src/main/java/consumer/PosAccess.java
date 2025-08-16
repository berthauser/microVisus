package consumer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.NoSuchElementException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.WebClient;
import model.Articulo;
import model.Oferta;

/**
 * @author BertHäuser
 * @date 30/09/2020 
 * @version 1.0
 * @copyright BertHäuser
 * @description "consumer" para todas las API's de
 * la parte server  
 * 
 */
public class PosAccess {
	
//	private static final String host = "192.168.0.15";
	private static String host;
	private static Integer port;
	private static ArrayList<Oferta> Ofertas = new ArrayList<Oferta>();
	
	public static Future<Articulo> getCodigoBarra20(Double cantComp1, Double cantComp2, String plu)
			throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Articulo> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.get(port, host, "/api/articulos/20/" + cantComp1 + "/" + cantComp2 + "/" + plu).send(ar -> {
			if (ar.succeeded()) {

				JsonObject jo = ar.result().bodyAsJsonArray().getJsonObject(0);

				Articulo articulo = new Articulo(jo.getString("leyenda"), jo.getDouble("cant_comprada"),
						jo.getString("abreviatura"), jo.getDouble("tot_a_pagar"), jo.getDouble("gravamen"),
						jo.getString("codigobarra"), jo.getInteger("plu"), jo.getInteger("valor_umedida"),
						jo.getString("tipo_decremento"));

				promise.complete(articulo);
			} else {
				System.out.println("Something went wrong " + ar.cause().getMessage());
			}
		});
		return promise.future();
	}

	public static Future<Articulo> getBC77Unidad(String codigoBarra)
			throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Articulo> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.get(port, host, "/api/articulos/unidad/" + codigoBarra).send(ar -> {
			if (ar.succeeded()) {

				JsonObject jo = ar.result().bodyAsJsonArray().getJsonObject(0);

				// Este objeto JSON viene del modelo de Articulo del backend
				// analizo si el producto "pistoleado" tiene descuento por cantidad
				// si TRUE creo objetos nuevos en la clase "Oferta"
				if (jo.getBoolean("descuento_masivo")) {
//					Oferta oferta = new Oferta(jo.getString("codigoBarra"), jo.getDouble(""), jo.getDouble(""));
					new Oferta(jo.getString("codigoBarra"), jo.getDouble("cantidad_minima"), jo.getDouble("descuento_por_cantidad"));
				}
				
				Articulo articulo = new Articulo(jo.getString("leyenda"), jo.getDouble("cant_comprada"),
						jo.getString("abreviatura"), jo.getDouble("tot_a_pagar"), jo.getDouble("gravamen"),
						jo.getString("codigobarra"), jo.getInteger("plu"), jo.getInteger("valor_umedida"),
						jo.getString("tipo_decremento"));
				
				promise.complete(articulo);
			} else {
				System.out.println("Something went wrong " + ar.cause().getMessage());
			}
		});
		return promise.future();
	}
	
	public static Future<Articulo> getBC77Bulto(String codigoBarra)
			throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Articulo> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.get(port, host, "/api/articulos/bulto/" + codigoBarra).send(ar -> {
			if (ar.succeeded()) {

				JsonObject jo = ar.result().bodyAsJsonArray().getJsonObject(0);

				Articulo articulo = new Articulo(jo.getString("leyenda"), jo.getDouble("cant_comprada"),
						jo.getString("abreviatura"), jo.getDouble("tot_a_pagar"), jo.getDouble("gravamen"),
						jo.getString("codigobarra"), jo.getInteger("plu"), jo.getInteger("valor_umedida"),
						jo.getString("tipo_decremento"));
				promise.complete(articulo);
			} else {
				System.out.println("Something went wrong " + ar.cause().getMessage());
			}
		});
		return promise.future();
	}

	public static Future<Articulo> updateCantidad(Double cantComp1, Double cantComp2, Integer vumedida, Integer plu)
			throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Articulo> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.put(port, host, "/api/articulos/updateCant/" + cantComp1 + "/" + cantComp2 + "/" + vumedida + "/" + plu)
				.send(ar -> {
					if (ar.succeeded()) {
						System.out.println("El Artículo" + " - " + plu + "fue actualizado por CANTIDAD");
						promise.complete();
					} else {
						promise.fail(new NoSuchElementException(
								"Fallo de operación de actualización por CANTIDAD " + ar.cause().getMessage()));
					}
				});
		return promise.future();
	}
	
	public static Future<Articulo> updateExistencia(Double cantComp1, Double cantComp2, Integer plu)
			throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Articulo> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.put(port, host, "/api/articulos/updateExis/" + cantComp1 + "/" + cantComp2 + "/" + plu).send(ar -> {
			if (ar.succeeded()) {
				System.out.println("El Artículo" + " - " + plu + "fue actualizado por EXISTENCIA");
				promise.complete();
			} else {
				promise.fail(new NoSuchElementException(
						"Fallo de operación de actualización por EXISTENCIA " + ar.cause().getMessage()));
			}
		});
		return promise.future();
	}
	
	public static Future<Integer> insertVenta(Integer idafip, String tipo_venta, Integer nrodoc_persona,
			String tperso_persona, Integer nrodoc_vendedor, String tperso_vendedor, Integer idfinanciacion,
			Integer cancuotas, LocalDate fecha_comprobante, Integer punto_venta, Integer numero_comprobante, String cae,
			LocalDate fecha_vtocae, String situacion_fiscal, String nombre_cliente, Integer numero_remito,
			Double coeficiente, Double bonificacion, String obs_generales, String obs_comerciales, String obs_afip,
			String estado) throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Integer> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.post(port, host, "/api/ventas/insertVenta")
				.sendJsonObject(new JsonObject().put("idafip", idafip).put("tipo_venta", tipo_venta)
						.put("nrodoc_persona", nrodoc_persona).put("tperso_persona", tperso_persona)
						.put("nrodoc_vendedor", nrodoc_vendedor).put("tperso_vendedor", tperso_vendedor)
						.put("idfinanciacion", idfinanciacion).put("cancuotas", cancuotas)
						.put("fecha_comprobante", fecha_comprobante).put("punto_venta", punto_venta)
						.put("numero_comprobante", numero_comprobante).put("cae", cae).put("fecha_vtocae", fecha_vtocae)
						.put("situacion_fiscal", situacion_fiscal).put("nombre_cliente", nombre_cliente)
						.put("numero_remito", numero_remito).put("coeficiente", coeficiente)
						.put("bonificacion", bonificacion).put("obs_generales", obs_generales)
						.put("obs_comerciales", obs_comerciales).put("obs_afip", obs_afip).put("estado", estado),
						ar -> {
							if (ar.succeeded()) {
								System.out.println("La venta: " + ar.result().bodyAsJsonObject().getInteger("idventa")
										+ "fue ingresada exitosamente");
								promise.complete(ar.result().bodyAsJsonObject().getInteger("idventa"));
							} else {
								promise.fail(new NoSuchElementException(
										"Fallo de operación de inserción de VENTAS" + ar.cause().getMessage()));
							}
						});
		return promise.future();
	}
	
	public static Future<Integer> insertVentaItems(Integer idventa, Integer idarticulo, Integer cantidad,
			Double precio_unitario, Double descuento_articulo, Double saldo_articulo)
			throws FileNotFoundException, IOException, ParseException {

		leerConfiguracionJson();

		Promise<Integer> promise = Promise.promise();

		WebClient client = WebClient.create(Vertx.vertx());
		client.post(port, host, "/api/ventas/insertVentaItems")
				.sendJsonObject(new JsonObject().put("idventa", idventa).put("idarticulo", idarticulo)
						.put("cantidad", cantidad).put("precio_unitario", precio_unitario)
						.put("descuento_articulo", descuento_articulo).put("saldo_articulo", saldo_articulo), ar -> {
							if (ar.succeeded()) {
								System.out.println("El Ítem: " + ar.result().bodyAsJsonObject().getInteger("idarticulo")
										+ "fue ingresado exitosamente");
								promise.complete();
							} else {
								promise.fail(new NoSuchElementException(
										"Fallo de operación de inserción de los ITEMS de VENTAS"
												+ ar.cause().getMessage()));
							}
						});
		return promise.future();
	}
	
	private static void leerConfiguracionJson() throws FileNotFoundException, IOException, ParseException {
// 		for static access, uses the class name directly
//		InputStream is = PosAccess.class.getResourceAsStream("/application.json"); // FUNCION PARA EL IDE
		InputStream is = PosAccess.class.getResourceAsStream("/resources/application.json");
		String text = new String(is.readAllBytes(), StandardCharsets.UTF_8); // readAllBytes a partir de Java 9 		
		// parsear a Java
	    JSONParser jsonParser = new JSONParser();		
	    JSONObject jsonObject = (JSONObject) jsonParser.parse(text);
		
	    host = jsonObject.get("host").toString();
		port = Integer.valueOf(jsonObject.get("port").toString());
	}		
		
}