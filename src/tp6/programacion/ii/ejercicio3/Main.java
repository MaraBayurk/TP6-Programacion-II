/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp6.programacion.ii.ejercicio3;

/**
 *
 * @author marabayurk
 */
public class Main {
    public static void main(String[] args) {
        Universidad uni = new Universidad("Universidad Nacional");

        // 1. Crear profesores
        Profesor prof1 = new Profesor("P001", "Dr. Juan Pérez", "Matemática");
        Profesor prof2 = new Profesor("P002", "Dra. Ana Gómez", "Física");
        Profesor prof3 = new Profesor("P003", "Lic. Laura Díaz", "Historia");

        // 2. Crear cursos
        Curso c1 = new Curso("C101", "Álgebra");
        Curso c2 = new Curso("C102", "Cálculo");
        Curso c3 = new Curso("C103", "Mecánica");
        Curso c4 = new Curso("C104", "Electromagnetismo");
        Curso c5 = new Curso("C105", "Historia Medieval");

        // 3. Agregar a universidad
        uni.agregarProfesor(prof1);
        uni.agregarProfesor(prof2);
        uni.agregarProfesor(prof3);
        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        // 4. Asignar profesores a cursos
        uni.asignarProfesorACurso("C101", "P001");
        uni.asignarProfesorACurso("C102", "P001");
        uni.asignarProfesorACurso("C103", "P002");
        uni.asignarProfesorACurso("C104", "P002");
        uni.asignarProfesorACurso("C105", "P003");

        // 5. Listar cursos y profesores
        System.out.println("=== Listado de cursos ===");
        uni.listarCursos();
        System.out.println("=== Listado de profesores ===");
        uni.listarProfesores();

        // 6. Cambiar profesor de un curso
        uni.asignarProfesorACurso("C105", "P001"); // Historia pasa a prof1
        System.out.println("=== Después de reasignar C105 a prof1 ===");
        uni.listarProfesores();

        // 7. Remover un curso
        uni.eliminarCurso("C102");
        System.out.println("=== Después de eliminar C102 ===");
        uni.listarProfesores();

        // 8. Remover un profesor
        uni.eliminarProfesor("P002");
        System.out.println("=== Después de eliminar P002 ===");
        uni.listarCursos();

        // 9. Reporte cursos por profesor
        uni.reporteCantidadCursosPorProfesor();
    }
}

