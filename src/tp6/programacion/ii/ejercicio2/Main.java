/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp6.programacion.ii.ejercicio2;

/**
 *
 * @author marabayurk
 */
public class Main {
    public static void main(String[] args) {
        // 1. Crear biblioteca
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Central");

        // 2. Crear autores
        Autor autor1 = new Autor("A001", "Gabriel García Márquez", "Colombiana");
        Autor autor2 = new Autor("A002", "J.K. Rowling", "Británica");
        Autor autor3 = new Autor("A003", "Isabel Allende", "Chilena");

        // 3. Agregar libros
        miBiblioteca.agregarLibro("L001", "Cien años de soledad", 1967, autor1);
        miBiblioteca.agregarLibro("L002", "Harry Potter y la piedra filosofal", 1997, autor2);
        miBiblioteca.agregarLibro("L003", "Harry Potter y la cámara secreta", 1998, autor2);
        miBiblioteca.agregarLibro("L004", "La casa de los espíritus", 1982, autor3);
        miBiblioteca.agregarLibro("L005", "Eva Luna", 1987, autor3);

        // 4. Listar todos los libros
        System.out.println("=== Listado de libros ===");
        miBiblioteca.listarLibros();

        // 5. Buscar libro por ISBN
        System.out.println("=== Buscar libro L003 ===");
        Libro buscado = miBiblioteca.buscarLibroPorIsbn("L003");
        if (buscado != null) buscado.mostrarInfo();

        // 6. Filtrar libros por año 1997
        System.out.println("=== Libros publicados en 1997 ===");
        miBiblioteca.filtrarLibrosPorAnio(1997);

        // 7. Eliminar libro L002
        miBiblioteca.eliminarLibro("L002");
        System.out.println("=== Libros luego de eliminar L002 ===");
        miBiblioteca.listarLibros();

        // 8. Cantidad total de libros
        System.out.println("Cantidad total de libros: " + miBiblioteca.obtenerCantidadLibros());

        // 9. Mostrar autores disponibles
        System.out.println("=== Autores disponibles ===");
        miBiblioteca.mostrarAutoresDisponibles();
    }
}

