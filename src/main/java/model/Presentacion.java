package model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Packaging del producto. Hormas, blister, caja, ristra, etc.
 */

public class Presentacion {
	private IntegerProperty idpresentacion;
	private StringProperty contenedor;
	private DoubleProperty unidades;
	private DoubleProperty valor_umedida;
	private StringProperty decremento;
	
	public Presentacion() {
		this.idpresentacion = new SimpleIntegerProperty();
		this.contenedor = new SimpleStringProperty();
		this.unidades = new SimpleDoubleProperty();
		this.valor_umedida = new SimpleDoubleProperty();
		this.decremento = new SimpleStringProperty();
	}

	public Presentacion(String contenedor, Double unidades,	Double valor_umedida, String decremento) {
		this();
		this.contenedor.set(contenedor);
		this.unidades.set(unidades);
		this.valor_umedida.set(valor_umedida);
		this.decremento.set(decremento);
	}

	public IntegerProperty getIdPresentacion() {
		return idpresentacion;
	}
	
	public void setContenedor(String contenedor) {
		this.contenedor.set(contenedor);
	}

	public void setUnidades(Double unidades) {
		this.unidades.set(unidades);
	}

	public void setValor_umedida(Double valor_umedida) {
		this.valor_umedida.set(valor_umedida);
	}

	public void setDecremento(String decremento) {
		this.decremento.set(decremento);
	}

	public IntegerProperty idpresentacionProperty() {
		return idpresentacion;
	}
	
	public StringProperty contenedorProperty() {
		return contenedor;
	}
	
	public String getContenedor() {
		return this.contenedorProperty().get();
	}
	
	public DoubleProperty unidadesProperty() {
		return unidades;
	}
	
	public double getUnidades() {
		return this.unidadesProperty().get();
	}
	
	public void setUnidades(double unidades) {
		this.unidadesProperty().set(unidades);
	}
	
	public DoubleProperty valor_umedidaProperty() {
		return valor_umedida;
	}
	
	public double getValor_umedida() {
		return this.valor_umedidaProperty().get();
	}
	
	public void setValor_umedida(double valor_umedida) {
		this.valor_umedidaProperty().set(valor_umedida);
	}
	
	public StringProperty decrementoProperty() {
		return decremento;
	}
	
	public enum tipo_decremento {
		EXISTENCIA("Existencia"),
		CANTIDAD("Cantidad");

		private final String tdecremento;

		private tipo_decremento(String tdecremento) {
			this.tdecremento = tdecremento;
		}

		public String getDecremento() {
			return tdecremento;
		}
	}
	
}