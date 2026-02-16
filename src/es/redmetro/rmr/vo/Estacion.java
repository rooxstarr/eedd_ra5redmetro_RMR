package es.redmetro.rmr.vo;

public class Estacion {
	private String codigo;
	private String nombre;
	public String direccion;
	public boolean esIntercambiador;
	
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Estacion(String codigo, String nombre, String direccion, boolean esIntercambiador) {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.direccion = direccion;
		this.esIntercambiador = esIntercambiador;
	}
	
	

}
