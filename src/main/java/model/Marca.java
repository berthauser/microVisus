package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Marcas
 */

public class Marca {
	private IntegerProperty idmarca;
	private StringProperty descripcion;
	
	public Marca() {
		this.idmarca = new SimpleIntegerProperty();
		this.descripcion = new SimpleStringProperty();
	}
	
	public Marca(String descripcion) {
		this();
		this.descripcion.set(descripcion);
	}

	public IntegerProperty getIdmarca() {
		return idmarca;
	}

	public StringProperty getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion.set(descripcion);
	}

}