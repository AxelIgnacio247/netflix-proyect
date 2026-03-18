package org.example.model;

public class Categoria {

	private int id;
	private String nombre;
	private String clasificacion;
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
	public String getClasificacion() {
		return clasificacion;
	}
	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}
	public Categoria() {
		
	}
	public Categoria(int id, String nombre, String clasificacion) {
		this.id = id;
		this.nombre = nombre;
		this.clasificacion = clasificacion;
	}
	@Override
	public String toString() {
		return "Categoria [id=" + id + ", nombre=" + nombre + ", clasificacion=" + clasificacion + "]";
	}
	
}
