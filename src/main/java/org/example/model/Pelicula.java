package org.example.model;

//import org.example.model.Categoria;
//import org.example.model.Directores;

public class Pelicula {
	private int id;
	private String nombre;
	private int anio;
	private int estrellas;
	private Categoria categoriaId;
	private Directores directorId;
	
	public Categoria getCategoriaId() {
		return categoriaId;
	}
	public void setCategoriaId(Categoria categoriaId) {
		this.categoriaId = categoriaId;
	}
	public Directores getDirectorId() {
		return directorId;
	}
	public void setDirectorId(Directores directorId) {
		this.directorId = directorId;
	}
	public Pelicula() {
	}
	public Pelicula(int id, String nombre, int anio, int estrellas, Categoria categoriaId, Directores directorId) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.anio = anio;
		this.estrellas = estrellas;
		this.categoriaId = categoriaId;
		this.directorId = directorId;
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
	public int getAnio() {
		return anio;
	}
	public void setAnio(int anio) {
		this.anio = anio;
	}
	public int getEstrellas() {
		return estrellas;
	}
	public void setEstrellas(int estrellas) {
		this.estrellas = estrellas;
	}

	@Override
	public String toString() {
		return "Pelicula [id=" + id + ", nombre=" + nombre + ", anio=" + anio + ", estrellas=" + estrellas
				+ ", categoriaId=" + categoriaId + ", directorId=" + directorId + "]";
	}
	
	
	
}
