/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp6.programacion.ii.ejercicio1;

/**
 *
 * @author marabayurk
 */
public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // 1. Crear productos
        Producto p1 = new Producto("P001", "Leche", 500, 20, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Televisor", 2500, 5, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Remera", 1200, 15, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Silla", 3000, 8, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Pan", 200, 50, CategoriaProducto.ALIMENTOS);

        // Agregar productos al inventario
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        // 2. Listar todos los productos
        System.out.println("=== Listado de productos ===");
        inventario.listarProductos();

        // 3. Buscar producto por ID
        System.out.println("=== Buscar producto P003 ===");
        Producto buscado = inventario.buscarProductoPorId("P003");
        if (buscado != null) buscado.mostrarInfo();

        // 4. Filtrar por categoría ALIMENTOS
        System.out.println("=== Productos de categoría ALIMENTOS ===");
        inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);

        // 5. Eliminar producto P002
        inventario.eliminarProducto("P002");
        System.out.println("=== Productos luego de eliminar P002 ===");
        inventario.listarProductos();

        // 6. Actualizar stock de P001
        inventario.actualizarStock("P001", 30);
        System.out.println("=== Productos luego de actualizar stock P001 ===");
        inventario.listarProductos();

        // 7. Total stock
        System.out.println("Total stock disponible: " + inventario.obtenerTotalStock());

        // 8. Producto con mayor stock
        System.out.println("=== Producto con mayor stock ===");
        Producto mayor = inventario.obtenerProductoConMayorStock();
        if (mayor != null) mayor.mostrarInfo();

        // 9. Filtrar productos entre $1000 y $3000
        System.out.println("=== Productos entre $1000 y $3000 ===");
        inventario.filtrarProductosPorPrecio(1000, 3000);

        // 10. Mostrar categorías disponibles
        System.out.println("=== Categorías disponibles ===");
        inventario.mostrarCategoriasDisponibles();
    }
}
