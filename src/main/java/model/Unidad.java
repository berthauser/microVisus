package model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/*
 * Unidades de Medida (kilos, litros, etc)
 */
public class Unidad {
	private IntegerProperty idmarca;
	private StringProperty nombre;
	private StringProperty abreviatura;
	
	public Unidad() {
		this.idmarca = new SimpleIntegerProperty();
		this.nombre = new SimpleStringProperty();
		this.abreviatura = new SimpleStringProperty();
	}

	public Unidad(Integer idmarca, String nombre, String abreviatura) {
		this();
		this.idmarca.set(idmarca);
		this.nombre.set(nombre);
		this.abreviatura.set(abreviatura);
	}

	public StringProperty getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre.set(nombre);
	}

	public StringProperty getAbreviatura() {
		return abreviatura;
	}

	public void setAbreviatura(String abreviatura) {
		this.abreviatura.set(abreviatura);
	}

	public IntegerProperty getIdmarca() {
		return idmarca;
	}
	
}