package model;

public class VentaItem {
	private Integer iditem;
	private Integer idventa;
	private Integer idarticulo;
	private Integer cantidad;
	private Double precio_unitario;
	private Double descuento_articulo;
	private Double saldo_articulo;
	
	public Integer getIditem() {
		return iditem;
	}

	public Integer getIdventa() {
		return idventa;
	}
	
	public Integer getIdarticulo() {
		return idarticulo;
	}
	
	public Integer getCantidad() {
		return cantidad;
	}
	
	public Double getPrecio_unitario() {
		return precio_unitario;
	}
	
	public Double getDescuento_articulo() {
		return descuento_articulo;
	}
	
	public Double getSaldo_articulo() {
		return saldo_articulo;
	}
	
	public void setIdventa(Integer idventa) {
		this.idventa = idventa;
	}
	
	public void setIdarticulo(Integer idarticulo) {
		this.idarticulo = idarticulo;
	}
	
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	
	public void setPrecio_unitario(Double precio_unitario) {
		this.precio_unitario = precio_unitario;
	}
	
	public void setDescuento_articulo(Double descuento_articulo) {
		this.descuento_articulo = descuento_articulo;
	}
	
	public void setSaldo_articulo(Double saldo_articulo) {
		this.saldo_articulo = saldo_articulo;
	}
	
}