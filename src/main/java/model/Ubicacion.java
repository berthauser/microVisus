package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Ubicación física de la mercadería dentro del depósito.
 * El atributo "matriz" define una matriz para ubicar
 * una mercadería dentro de una estantería. 
 */
public class Ubicacion {
	private IntegerProperty idubicacion;
	private StringProperty descripcion;
	private StringProperty numero;
	private IntegerProperty iddeposito;
	private Integer[][] matriz;
	
	public Ubicacion() {
		this.idubicacion = new SimpleIntegerProperty();
		this.descripcion = new SimpleStringProperty();
		this.numero = new SimpleStringProperty();
		this.iddeposito = new SimpleIntegerProperty();
	}

	public Ubicacion(String descripcion, String numero, Integer iddeposito, Integer[][] matriz) {
		this();
		this.descripcion.set(descripcion);
		this.numero.set(numero);
		this.iddeposito.set(iddeposito);
		this.setMatriz(matriz);
	}

	public StringProperty getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion.set(descripcion);
	}

	public void setNumero(String numero) {
		this.numero.set(numero);
	}

	public void setMatriz(Integer[][] matriz) {
		this.matriz = matriz;
	}

	public IntegerProperty getIdubicacion() {
		return idubicacion;
	}
	
	public StringProperty getNumero() {
		return numero;
	}
	
	public IntegerProperty getIddeposito() {
		return iddeposito;
	}
	
}