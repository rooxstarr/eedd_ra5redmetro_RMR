package es.redmetro.rmr.vo;

public class Color {

	private int idColor;
	private String nombre;
	private String codigoHexadecimal;
	
	public Color(int idColor, String nombre, String codigoHexadecimal) {
		super();
		this.idColor = idColor;
		this.nombre = nombre;
		this.codigoHexadecimal = codigoHexadecimal;
	}

	public int getIdColor() {
		return idColor;
	}

	public void setIdColor(int idColor) {
		this.idColor = idColor;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCodigoHexadecimal() {
		return codigoHexadecimal;
	}

	public void setCodigoHexadecimal(String codigoHexadecimal) {
		this.codigoHexadecimal = codigoHexadecimal;
	}

	
	}


