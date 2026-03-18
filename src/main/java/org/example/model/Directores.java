package org.example.model;

public class Directores {

	private int id;
	private String nombre;
	private String paisOrigen;
	private byte oscar;
	
	public Directores() {
	}

	public Directores(int id, String nombre, String paisOrigen, byte oscar) {
		this.id = id;
		this.nombre = nombre;
		this.paisOrigen = paisOrigen;
		this.oscar = oscar;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaisOrigen() {
		return paisOrigen;
	}

	public void setPaisOrigen(String paisOrigen) {
		this.paisOrigen = paisOrigen;
	}

	public byte getOscar() {
		return oscar;
	}

	public void setOscar(byte oscar) {
		this.oscar = oscar;
	}

	@Override
	public String toString() {
		return "Directores [id=" + id + ", nombre=" + nombre + ", paisOrigen=" + paisOrigen + ", oscar=" + oscar + "]";
	}
	
	
}
