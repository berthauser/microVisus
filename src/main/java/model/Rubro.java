package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Los Rubros o Familias de productos 
 * son las categorías en las que se 
 * clasifica el stock.
 */

public class Rubro {
	private IntegerProperty idrubro;
	private StringProperty descripcion;
	
	public Rubro() {
		this.idrubro = new SimpleIntegerProperty();
		this.descripcion = new SimpleStringProperty();
	}
	
	public Rubro(String descripcion) {
		this();
		this.descripcion.set(descripcion);
	}

	public IntegerProperty getIdrubro() {
		return idrubro;
	}

	public StringProperty getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion.set(descripcion);
	}
	
}