package model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Oferta {
	private final StringProperty codigobarra;
	private final DoubleProperty cantidad_minima;
	private final DoubleProperty descuento_por_cantidad;
	
	public Oferta() {
		this.codigobarra = new SimpleStringProperty();
		this.cantidad_minima = new SimpleDoubleProperty();
		this.descuento_por_cantidad = new SimpleDoubleProperty();
	}
	
	public Oferta(String codigobarra, Double cantidad_minima, Double descuento_por_cantidad) {
		this();
		this.codigobarra.set(codigobarra);
		this.cantidad_minima.set(cantidad_minima);
		this.descuento_por_cantidad.set(descuento_por_cantidad);
	}

	public final StringProperty codigobarraProperty() {
		return this.codigobarra;
	}
	
	public final String getCodigobarra() {
		return this.codigobarraProperty().get();
	}
	
	public final void setCodigobarra(final String codigobarra) {
		this.codigobarraProperty().set(codigobarra);
	}
	
	public final DoubleProperty cantidad_minimaProperty() {
		return this.cantidad_minima;
	}
	
	public final double getCantidad_minima() {
		return this.cantidad_minimaProperty().get();
	}
	
	public final void setCantidad_minima(final double cantidad_minima) {
		this.cantidad_minimaProperty().set(cantidad_minima);
	}
	
	public final DoubleProperty descuento_por_cantidadProperty() {
		return this.descuento_por_cantidad;
	}
	
	public final double getDescuento_por_cantidad() {
		return this.descuento_por_cantidadProperty().get();
	}
	
	public final void setDescuento_por_cantidad(final double descuento_por_cantidad) {
		this.descuento_por_cantidadProperty().set(descuento_por_cantidad);
	}
	
}