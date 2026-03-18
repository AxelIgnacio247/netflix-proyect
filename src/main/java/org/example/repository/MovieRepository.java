package org.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.example.model.Pelicula;
import org.example.util.DatabaseConnection;
import org.example.model.Directores;
import org.example.model.Categoria;


public class MovieRepository implements Repository<Pelicula> {
	
	private Connection getConnection() throws SQLException {
    	return DatabaseConnection.getConnection();
    }

	@Override
	public List<Pelicula> findAll() throws SQLException {
		List<Pelicula> peliculas = new ArrayList<>();
		try(Connection myConn = getConnection();
			Statement myStamt = myConn.createStatement();
			ResultSet myRes = myStamt.executeQuery("SELECT p.Id as pelicula_id, " +
		            "p.nombre as pelicula_nombre, " +
		            "p.anio, " +
		            "p.estrellas, " +
		            "d.Id as director_id, " +
		            "d.nombre as director_nombre, " +
		            "d.pais_origen, " +
		            "d.oscar, " +
		            "c.Id as categoria_id, " +
		            "c.nombre_categoria, " +
		            "c.clasificacion " +
		            "FROM pelicula p " +
		            "INNER JOIN directores d ON p.director_id = d.Id " +
		            "INNER JOIN categoria c ON p.categoria_id = c.Id")){
			while(myRes.next()){
				Pelicula p = createPelicula(myRes);
				peliculas.add(p);
				
			}
			return peliculas;
		}
	}
	
	@Override
	public Pelicula getByIdPelicula(Integer id) throws SQLException {
		Pelicula pelicula = null;
		try(Connection myConn = getConnection();
			PreparedStatement myStamt = myConn.prepareStatement("SELECT p.Id as pelicula_id, " +
		            "p.nombre as pelicula_nombre, " +
		            "p.anio, " +
		            "p.estrellas, " +
		            "d.Id as director_id, " +
		            "d.nombre as director_nombre, " +
		            "d.pais_origen, " +
		            "d.oscar, " +
		            "c.Id as categoria_id, " +
		            "c.nombre_categoria, " +
		            "c.clasificacion " +
		            "FROM pelicula p " +
		            "INNER JOIN directores d ON p.director_id = d.Id " +
		            "INNER JOIN categoria c ON p.categoria_id = c.Id" + 
		             " WHERE p.Id = ?")){
			 myStamt.setInt(1,id);
			try(ResultSet myRes = myStamt.executeQuery()){
				if(myRes.next()) {
					pelicula = createPelicula(myRes);
				}
			}
				
			}
		return pelicula;
	}

	@Override
	public void save(Pelicula pelicula) throws SQLException {
		String sql = "INSERT INTO pelicula (nombre, anio, estrellas, categoria_id, director_id) VALUES (?, ?, ?, ?, ?)";
		try(Connection myConn = getConnection();
			PreparedStatement myStamt = myConn.prepareStatement(sql)){
			myStamt.setString(1, pelicula.getNombre());
			myStamt.setInt(2, pelicula.getAnio());
			myStamt.setInt(3, pelicula.getEstrellas());
			myStamt.setInt(4, pelicula.getCategoriaId().getId());
			myStamt.setInt(5, pelicula.getDirectorId().getId());
			myStamt.executeUpdate();
		}
	}

	@Override
	public void delete(Integer id) throws SQLException {
		String sql = "DELETE FROM pelicula WHERE Id = ?";
		try(Connection myConn = getConnection();
			PreparedStatement myStamt = myConn.prepareStatement(sql)){
			myStamt.setInt(1, id);
			myStamt.executeUpdate();
		}
	}
	private Pelicula createPelicula(ResultSet rs) throws SQLException {

	    // 🎬 Director
	    Directores director = new Directores();
	    director.setId(rs.getInt("director_id"));
	    director.setNombre(rs.getString("director_nombre"));
	    director.setPaisOrigen(rs.getString("pais_origen"));
	    director.setOscar(rs.getByte("oscar"));

	    // 🎬 Categoria
	    Categoria categoria = new Categoria();
	    categoria.setId(rs.getInt("categoria_id"));
	    categoria.setNombre(rs.getString("nombre_categoria"));
	    categoria.setClasificacion(rs.getString("clasificacion"));

	    // 🎬 Pelicula
	    Pelicula pelicula = new Pelicula();
	    pelicula.setId(rs.getInt("pelicula_id"));
	    pelicula.setNombre(rs.getString("pelicula_nombre"));
	    pelicula.setAnio(rs.getInt("anio"));
	    pelicula.setEstrellas(rs.getInt("estrellas"));
	    pelicula.setDirectorId(director);
	    pelicula.setCategoriaId(categoria);
	    return pelicula;
	}

}
