package ejercicio;

public class Profesor extends Persona {
    private String especialidad;

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public void presentarse() {
        System.out.println("Soy el profesor " + getNombre() + ", tengo " + getEdad() + " años y enseño " + getEspecialidad() + ".");
    }
}
