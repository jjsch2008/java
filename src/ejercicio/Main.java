package ejercicio;

public class Main {
    public static void main(String[] args) {

        Persona persona1 = new Persona();
        persona1.setNombre("Juan");
        persona1.setEdad(25);
        persona1.saludar();

        Persona persona2 = new Persona();
        persona2.setNombre("Maria");
        persona2.setEdad(30);
        persona2.saludar();


        System.out.println("\n--- Prueba de edad negativa ---");
        Persona persona3 = new Persona();
        persona3.setNombre("Carlos");
        persona3.setEdad(-5);
        persona3.saludar(); // La edad no se establecerá y podría ser 0 o el valor por defecto.


        System.out.println("\n--- Parte 3 ---");
        Estudiante estudiante1 = new Estudiante();
        estudiante1.setNombre("Ana");
        estudiante1.setEdad(20);
        estudiante1.setPrograma("Tecnologo en Analisis y Desarrollo de Software");
        estudiante1.presentarse();
    }
}
