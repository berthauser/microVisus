package model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Articulo {
	private final StringProperty leyenda;
	private final DoubleProperty cantidad_comprada;
	private final StringProperty unidad;
	private final DoubleProperty subTotal;
	private final DoubleProperty gravamen;
	private final StringProperty codigobarra;
	private final IntegerProperty plu;
	private final IntegerProperty valor_umedida;
	private final StringProperty tipo_decremento;
	
	public Articulo() {
		this.leyenda = new SimpleStringProperty();
		this.cantidad_comprada = new SimpleDoubleProperty();
		this.unidad = new SimpleStringProperty();
		this.subTotal = new SimpleDoubleProperty();
		this.gravamen = new SimpleDoubleProperty();
		this.codigobarra = new SimpleStringProperty();
		this.plu = new SimpleIntegerProperty();
		this.valor_umedida = new SimpleIntegerProperty();
		this.tipo_decremento = new SimpleStringProperty();
	}

	public Articulo(String leyenda, Double cantidad_comprada, String unidad, Double subtotal, Double gravamen, String codigo_barra, 
			Integer plu, Integer valor_umedida, String tipo_decremento) {
		this();
		this.leyenda.set(leyenda);
		this.cantidad_comprada.set(cantidad_comprada);
		this.unidad.set(unidad);
		this.subTotal.set(subtotal);
		this.gravamen.set(gravamen);
		this.codigobarra.set(codigo_barra);
		this.plu.set(plu);
		this.valor_umedida.set(valor_umedida);
		this.tipo_decremento.set(tipo_decremento);
	}

	public StringProperty leyendaProperty() {
		return this.leyenda;
	}
	
	public String getLeyenda() {
		return this.leyendaProperty().get();
	}

	public void setLeyenda(final String leyenda) {
		this.leyendaProperty().set(leyenda);
	}
	
	public DoubleProperty cantidad_compradaProperty() {
		return this.cantidad_comprada;
	}
	
	public double getCantidad_comprada() {
		return this.cantidad_compradaProperty().get();
	}
	
	public void setCantidad_comprada(final double cantidad_comprada) {
		this.cantidad_compradaProperty().set(cantidad_comprada);
	}
	
	public StringProperty unidadProperty() {
		return this.unidad;
	}
	
	public String getUnidad() {
		return this.unidadProperty().get();
	}
	
	public void setUnidad(final String unidad) {
		this.unidadProperty().set(unidad);
	}
	
	public DoubleProperty subTotalProperty() {
		return this.subTotal;
	}
	
	public double getSubTotal() {
		return this.subTotalProperty().get();
	}
	
	public void setSubTotal(final double subTotal) {
		this.subTotalProperty().set(subTotal);
	}
	
	public DoubleProperty gravamenProperty() {
		return this.gravamen;
	}
	
	public double getGravamen() {
		return this.gravamenProperty().get();
	}

	public void setGravamen(final double gravamen) {
		this.gravamenProperty().set(gravamen);
	}
	
	public StringProperty codigobarraProperty() {
		return this.codigobarra;
	}
	
	public String getCodigobarra() {
		return this.codigobarraProperty().get();
	}
	
	public void setCodigobarra(final String codigobarra) {
		this.codigobarraProperty().set(codigobarra);
	}
	
	public IntegerProperty pluProperty() {
		return this.plu;
	}
	
	public int getPlu() {
		return this.pluProperty().get();
	}
	
	public void setPlu(final int plu) {
		this.pluProperty().set(plu);
	}
	
	public IntegerProperty valor_umedidaProperty() {
		return this.valor_umedida;
	}
	

	public int getValor_umedida() {
		return this.valor_umedidaProperty().get();
	}
	

	public void setValor_umedida(final int valor_umedida) {
		this.valor_umedidaProperty().set(valor_umedida);
	}
	
	public StringProperty tipo_decrementoProperty() {
		return this.tipo_decremento;
	}
	
	public String getTipo_Decremento() {
		return this.tipo_decrementoProperty().get();
	}
	
	public void setTipo_decremento(final String tipo_decremento) {
		this.tipo_decrementoProperty().set(tipo_decremento);
	}
	
	@Override
	public String toString() {
		return "Articulo [leyenda=" + leyenda + ", cantidad_comprada=" + cantidad_comprada + ", unidad=" + unidad
				+ ", subTotal=" + subTotal + "]";
	}

}