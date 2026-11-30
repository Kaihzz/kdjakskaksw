package Caiobostabrancalindo;

public class Carro {

	private int identificador;
	private String marca;
	private String modelo;
	private String categoria;
	private boolean isLocated;

	public int getIdentificador() {
		return identificador;
	}

	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public boolean isLocated() {
		return isLocated;
	}

	public void setLocated(boolean located) {
		this.isLocated = located;
	}
}