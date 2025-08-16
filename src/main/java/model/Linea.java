package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Líneas de productos. Subcategoría de Rubros.
 */

public class Linea {
	private IntegerProperty idlinea;
	private StringProperty descripcion;
	private IntegerProperty idrubro;
	private IntegerProperty idplu;
	
	public Linea() {
		this.idlinea = new SimpleIntegerProperty();
		this.descripcion = new SimpleStringProperty();
		this.idrubro = new SimpleIntegerProperty();
		this.idplu = new SimpleIntegerProperty();
	}
	
	public Linea(String descripcion) {
		this.descripcion.set(descripcion);
	}

	public IntegerProperty getIdlinea() {
		return idlinea;
	}

	public StringProperty getDescripcion() {
		return descripcion;
	}

	public IntegerProperty getIdrubro() {
		return idrubro;
	}

	public IntegerProperty getIdplu() {
		return idplu;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion.set(descripcion);
	}
	
}