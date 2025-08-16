package consumer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Configuracion;

public class ConfiguracionAccess {
//	private static final String HOST = "66.97.32.208";
	private static String host;
	private static Integer port;
	private static ObservableList<Configuracion> configuracionList = FXCollections.observableArrayList();
	
	public static Future<ObservableList<Configuracion>> getConfiguracion() throws IOException, ParseException {

		leerConfiguracionJson();

		Promise<ObservableList<Configuracion>> promise = Promise.promise(); // nuevo

		WebClient client = WebClient.create(Vertx.vertx());
		client.get(port, host, "/api/configuracion").send(asyncResult -> {
			if (asyncResult.succeeded()) {

				configuracionList.clear();

				HttpResponse<Buffer> response = asyncResult.result();

				response.bodyAsJsonArray().iterator().forEachRemaining(configuracion -> {
					JsonObject jo = (JsonObject) configuracion;

					configuracionList.add(new Configuracion(jo.getInteger("idconfiguracion"),
							jo.getString("razon_social"), jo.getString("nombre_fantasia"), jo.getString("email"),
							jo.getString("domicilio_comercial"), jo.getString("telefono_fijo"),
							jo.getString("telefono_movil"), jo.getString("localidad"), jo.getString("provincia"),
							jo.getString("codigo_postal"), jo.getString("situacion_fiscal"),
							jo.getString("domicilio_fiscal"), jo.getInteger("punto_venta"),
							jo.getString("iibb_convmultilateral"), jo.getString("cuit"),
							LocalDate.parse(jo.getString("fecha_iactividades")), jo.getBoolean("modo_produccion"),
							jo.getBoolean("modo_factura"), jo.getString("path_facturaspdf"),
							jo.getString("path_certproduccion"), jo.getString("path_certhomologacion"),
							jo.getString("path_claveprivada"), jo.getDouble("importe_afip")));
				});
				promise.complete(configuracionList);
//				System.out.println("Received response with status code " + response.statusCode());
//				System.out.println(response.bodyAsJsonArray());
			} else {
				promise.fail("Algo anduvo mal " + asyncResult.cause().getMessage());
			}
		});
		return promise.future();
	}
	
	private static void leerConfiguracionJson() throws FileNotFoundException, IOException, ParseException {
// 		for static access, uses the class name directly
//		InputStream is = ConfiguracionAccess.class.getResourceAsStream("/application.json"); // FUNCION PARA EL IDE
		InputStream is = ConfiguracionAccess.class.getResourceAsStream("/resources/application.json");
		String text = new String(is.readAllBytes(), StandardCharsets.UTF_8); // readAllBytes a partir de Java 9 		
		// parsear a Java
	    JSONParser jsonParser = new JSONParser();		
	    JSONObject jsonObject = (JSONObject) jsonParser.parse(text);
		
	    host = jsonObject.get("host").toString();
		port = Integer.valueOf(jsonObject.get("port").toString());
	}
	
}