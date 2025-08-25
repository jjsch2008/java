package ejercicio;

public class Main {
    public static void main(String[] args) {
        // Parte 1 (modificada para usar setters)
        System.out.println("--- Parte 1 y 2 ---");
        Persona persona1 = new Persona();
        persona1.setNombre("Juan");
        persona1.setEdad(25);
        persona1.saludar();

        Persona persona2 = new Persona();
        persona2.setNombre("Maria");
        persona2.setEdad(30);
        persona2.saludar();

        // Prueba de edad negativa
        System.out.println("\n--- Prueba de edad negativa ---");
        Persona persona3 = new Persona();
        persona3.setNombre("Carlos");
        persona3.setEdad(-5);
        persona3.saludar(); // La edad no se establecerá y podría ser 0 o el valor por defecto.

        // Parte 3
        System.out.println("\n--- Parte 3 ---");
        Estudiante estudiante1 = new Estudiante();
        estudiante1.setNombre("Ana");
        estudiante1.setEdad(20);
        estudiante1.setPrograma("Tecnologo en Analisis y Desarrollo de Software");
        estudiante1.presentarse();

        // Prueba de Profesor
        System.out.println("\n--- Prueba de Profesor ---");
        Profesor profesor1 = new Profesor();
        profesor1.setNombre("Juan Pablo");
        profesor1.setEdad(40);
        profesor1.setEspecialidad("Programación");
        profesor1.presentarse();
    }
}