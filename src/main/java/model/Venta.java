package model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Venta {
	private Integer idventa;
	private tipo_venta tventa;
	private Integer nrodoc_persona;
	private tipo_persona tperso_persona;
	private Integer nrodoc_vendedor;
	private tipo_persona tperso_vendedor;
	private Integer idfinanciacion;
	private Short cancuotas;
	private Instant fecha_comprobante;
	private Integer idafip;
	private Short punto_venta;
	private Integer numero_comprobante;
	private String cae;
	private Instant fecha_vtocae;
	private String situacion_fiscal;
	private String nombre_cliente;
	private Integer numero_remito;
	private Double coeficiente;
	private Double bonificacion;
	private String obs_generales;
	private String obs_comerciales;
	private String obs_afip;
	private tipo_venta estado;
	private List<VentaItem> itemsVenta;

	public Venta() {
		itemsVenta = new ArrayList<>();
	}

	public Integer getIdventa() {
		return idventa;
	}

	public tipo_venta getTventa() {
		return tventa;
	}

	public Integer getNrodoc_persona() {
		return nrodoc_persona;
	}

	public tipo_persona getTperso_persona() {
		return tperso_persona;
	}

	public Integer getNrodoc_vendedor() {
		return nrodoc_vendedor;
	}

	public tipo_persona getTperso_vendedor() {
		return tperso_vendedor;
	}

	public Integer getIdfinanciacion() {
		return idfinanciacion;
	}

	public Short getCancuotas() {
		return cancuotas;
	}

	public Instant getFecha_comprobante() {
		return fecha_comprobante;
	}

	public Integer getIdafip() {
		return idafip;
	}

	public Short getPunto_venta() {
		return punto_venta;
	}

	public Integer getNumero_comprobante() {
		return numero_comprobante;
	}

	public String getCae() {
		return cae;
	}

	public Instant getFecha_vtocae() {
		return fecha_vtocae;
	}

	public String getSituacion_fiscal() {
		return situacion_fiscal;
	}

	public String getNombre_cliente() {
		return nombre_cliente;
	}

	public Integer getNumero_remito() {
		return numero_remito;
	}

	public Double getCoeficiente() {
		return coeficiente;
	}

	public Double getBonificacion() {
		return bonificacion;
	}

	public String getObs_generales() {
		return obs_generales;
	}

	public String getObs_comerciales() {
		return obs_comerciales;
	}

	public String getObs_afip() {
		return obs_afip;
	}

	public tipo_venta getEstado() {
		return estado;
	}

	public List<VentaItem> getItemsVenta() {
		return itemsVenta;
	}

	public void setTventa(tipo_venta tventa) {
		this.tventa = tventa;
	}

	public void setNrodoc_persona(Integer nrodoc_persona) {
		this.nrodoc_persona = nrodoc_persona;
	}

	public void setTperso_persona(tipo_persona tperso_persona) {
		this.tperso_persona = tperso_persona;
	}

	public void setNrodoc_vendedor(Integer nrodoc_vendedor) {
		this.nrodoc_vendedor = nrodoc_vendedor;
	}

	public void setTperso_vendedor(tipo_persona tperso_vendedor) {
		this.tperso_vendedor = tperso_vendedor;
	}

	public void setIdfinanciacion(Integer idfinanciacion) {
		this.idfinanciacion = idfinanciacion;
	}

	public void setCancuotas(Short cancuotas) {
		this.cancuotas = cancuotas;
	}

	public void setFecha_comprobante(Instant fecha_comprobante) {
		this.fecha_comprobante = fecha_comprobante;
	}

	public void setIdafip(Integer idafip) {
		this.idafip = idafip;
	}

	public void setPunto_venta(Short punto_venta) {
		this.punto_venta = punto_venta;
	}

	public void setNumero_comprobante(Integer numero_comprobante) {
		this.numero_comprobante = numero_comprobante;
	}

	public void setCae(String cae) {
		this.cae = cae;
	}

	public void setFecha_vtocae(Instant fecha_vtocae) {
		this.fecha_vtocae = fecha_vtocae;
	}

	public void setSituacion_fiscal(String situacion_fiscal) {
		this.situacion_fiscal = situacion_fiscal;
	}

	public void setNombre_cliente(String nombre_cliente) {
		this.nombre_cliente = nombre_cliente;
	}

	public void setNumero_remito(Integer numero_remito) {
		this.numero_remito = numero_remito;
	}

	public void setCoeficiente(Double coeficiente) {
		this.coeficiente = coeficiente;
	}

	public void setBonificacion(Double bonificacion) {
		this.bonificacion = bonificacion;
	}

	public void setObs_generales(String obs_generales) {
		this.obs_generales = obs_generales;
	}

	public void setObs_comerciales(String obs_comerciales) {
		this.obs_comerciales = obs_comerciales;
	}

	public void setObs_afip(String obs_afip) {
		this.obs_afip = obs_afip;
	}

	public void setEstado(tipo_venta estado) {
		this.estado = estado;
	}

	public void setItemsVenta(List<VentaItem> itemsVenta) {
		this.itemsVenta = itemsVenta;
	}

	public enum estado_venta {
		PENDIENTE("Pendiente"),
		PAGADA("Pagada"),
		ANULADA("Anulada");
		
		private final String eventa;

		private estado_venta(String eventa) {
			this.eventa = eventa;
		}

		public String getEventa() {
			return eventa;
		}
	}
	
	public enum tipo_venta {
		EFECTIVO("Efectivo"),
		TDEBITO("Tarjeta Débito"),
		TCREDITO("Tarjeta Crédito");
		
		private final String tventa;

		private tipo_venta(String tventa) {
			this.tventa = tventa;
		}

		public String getTventa() {
			return tventa;
		}
	}
	
	public enum tipo_persona {
		CLIENTE("Cliente"),
		PROVEEDOR("Proveedor"),
		TRANSPORTISTA("Transportista"),
		EMPRESA("Empresa"),
		STAFF("Staff"),
		VENDEDOR("Vendedor");
		
		private final String tpersona;

		private tipo_persona(String tpersona) {
			this.tpersona = tpersona;
		}

		public String getTpersona() {
			return tpersona;
		}
	}
	
}