package es.redmetro.rmr.vo;

public class LineaEstacion {
	
	private int numeroOrden;
	private Linea linea;
	private Estacion estacion;
	public int getNumeroOrden() {
		return numeroOrden;
	}
	public void setNumeroOrden(int numeroOrden) {
		this.numeroOrden = numeroOrden;
	}
	public Linea getLinea() {
		return linea;
	}
	public void setLinea(Linea linea) {
		this.linea = linea;
	}
	public Estacion getEstacion() {
		return estacion;
	}
	public void setEstacion(Estacion estacion) {
		this.estacion = estacion;
	}
	
	public LineaEstacion(int numeroOrden, Linea linea, Estacion estacion) {
		super();
		this.numeroOrden = numeroOrden;
		this.linea = linea;
		this.estacion = estacion;
	}
	
	

}
