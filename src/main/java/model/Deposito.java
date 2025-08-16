package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Nomencla o titula los depósitos de mercadería	
 * 
 */
public class Deposito {
	private final IntegerProperty iddeposito;
	private final StringProperty descripcion;
	
	public Deposito() {
		this.iddeposito = new SimpleIntegerProperty();
		this.descripcion = new SimpleStringProperty();
	}
	
	public Deposito(String descripcion) {
		this();
		this.descripcion.set(descripcion);
	}

	public IntegerProperty getIddeposito() {
		return iddeposito;
	}

	public StringProperty getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion.set(descripcion);
	}
	
}