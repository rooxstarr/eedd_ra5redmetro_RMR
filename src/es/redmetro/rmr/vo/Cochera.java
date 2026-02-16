package es.redmetro.rmr.vo;

public class Cochera {

	private int identificador;
	private boolean esDeposito;
	protected String nombre;
	protected String direccion;
	
	public Cochera(int identificador, boolean esDeposito, String nombre, String direccion) {
		super();
		this.identificador = identificador;
		this.esDeposito = esDeposito;
		this.nombre = nombre;
		this.direccion = direccion;
	}

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public boolean isEsDeposito() {
		return esDeposito;
	}

	public void setEsDeposito(boolean esDeposito) {
		this.esDeposito = esDeposito;
	}

}
