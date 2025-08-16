package util;

import io.vertx.core.Future;
import io.vertx.core.Promise;

public class CalcularNeto {
	
	private Double bruto;
	private Double alicuota;
	
	public CalcularNeto(Double bruto, Double alicuota) {
		this.bruto = bruto;
		this.alicuota = alicuota;
	}
	
	private Double neto;
	
	public Future<Double> calcular_neto() { 
		Promise<Double> promise = Promise.promise();
		alicuota = 1 + (alicuota / 100); // 1.21
		neto = bruto / alicuota;
		promise.complete(neto);
		return promise.future();
	}	
	
}