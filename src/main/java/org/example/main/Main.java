package org.example.main;
import org.example.repository.MovieRepository;

import java.sql.SQLException;
import java.util.Scanner;

import org.example.model.Pelicula;
import org.example.model.Categoria;
import org.example.model.Directores;
import org.example.repository.Repository;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Repository<Pelicula> repository = null;

		try {
			repository = new MovieRepository();
			System.out.println("=== Netflix Project ===");
			System.out.println("1. Listar todas las peliculas");
			System.out.println("2. Buscar pelicula por ID");
			System.out.println("3. Agregar nueva pelicula");
			System.out.println("4. Eliminar pelicula");
			System.out.println("5. Salir");
			System.out.print("Seleccione una opcion: ");

			int opcion = scanner.nextInt();
			scanner.nextLine();

			switch(opcion) {
				case 1:
					System.out.println("\nListando las peliculas disponibles:");
					repository.findAll().forEach(System.out::println);
					break;
				case 2:
					System.out.print("Ingrese el ID de la pelicula: ");
					int idBuscar = scanner.nextInt();
					Pelicula p = repository.getByIdPelicula(idBuscar);
					if(p != null) {
						System.out.println("Pelicula encontrada: " + p);
					} else {
						System.out.println("Pelicula no encontrada.");
					}
					break;
				case 3:
					System.out.println("Agregar nueva pelicula:");
					System.out.print("Nombre: ");
					String nombre = scanner.nextLine();
					System.out.print("Anio: ");
					int anio = scanner.nextInt();
					System.out.print("Estrellas (1-5): ");
					int estrellas = scanner.nextInt();
					System.out.print("ID Categoria: ");
					int idCat = scanner.nextInt();
					System.out.print("ID Director: ");
					int idDir = scanner.nextInt();

					Categoria cat = new Categoria();
					cat.setId(idCat);
					Directores dir = new Directores();
					dir.setId(idDir);

					Pelicula nueva = new Pelicula();
					nueva.setNombre(nombre);
					nueva.setAnio(anio);
					nueva.setEstrellas(estrellas);
					nueva.setCategoriaId(cat);
					nueva.setDirectorId(dir);

					repository.save(nueva);
					System.out.println("Pelicula agregada exitosamente!");
					break;
				case 4:
					System.out.print("Ingrese el ID de la pelicula a eliminar: ");
					int idEliminar = scanner.nextInt();
					repository.delete(idEliminar);
					System.out.println("Pelicula eliminada exitosamente!");
					break;
				case 5:
					System.out.println("Saliendo...");
					break;
				default:
					System.out.println("Opcion invalida.");
			}

		} catch (SQLException e) {
			System.err.println("Error de base de datos: " + e.getMessage());
			e.printStackTrace();
		} catch (Exception e) {
			System.err.println("Error inesperado: " + e.getMessage());
			e.printStackTrace();
		} finally {
			scanner.close();
		}
	}
}