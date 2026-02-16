package es.redmetro.rmr.vo;

import java.util.Date;

public class Tren {
	private String codigoTren;
	private String modelo;
	private String empresa;
	private Date fechaREserva;
	private Linea linea;
	private Cochera cochera;
	public String getCodigoTren() {
		return codigoTren;
	}
	public void setCodigoTren(String codigoTren) {
		this.codigoTren = codigoTren;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getEmpresa() {
		return empresa;
	}
	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}
	public Date getFechaREserva() {
		return fechaREserva;
	}
	public void setFechaREserva(Date fechaREserva) {
		this.fechaREserva = fechaREserva;
	}
	public Linea getLinea() {
		return linea;
	}
	public void setLinea(Linea linea) {
		this.linea = linea;
	}
	public Cochera getCochera() {
		return cochera;
	}
	public void setCochera(Cochera cochera) {
		this.cochera = cochera;
	}
	
	public Tren(String codigoTren, String modelo, String empresa, Date fechaREserva, Linea linea, Cochera cochera) {
		super();
		this.codigoTren = codigoTren;
		this.modelo = modelo;
		this.empresa = empresa;
		this.fechaREserva = fechaREserva;
		this.linea = linea;
		this.cochera = cochera;
	}
	
	

}
