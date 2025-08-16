package util;

import io.vertx.core.Future;
import io.vertx.core.Promise;

public class CalcularIVA {

	private Double neto;

	public CalcularIVA(Double neto) {
		this.neto = neto;
	}

	public Future<Double> calcular_iva() { 
		Promise<Double> promise = Promise.promise();
		Double alicuota = 0.21;
		Double iva = neto * alicuota;
		promise.complete(iva);
		return promise.future();
	}

}