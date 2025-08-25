package ejercicio;

public class Estudiante extends Persona {
    private String programa;

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    @Override
    public void presentarse() {
        System.out.println("Soy " + getNombre() + ", aprendiz de " + getPrograma() + ", y tengo " + getEdad() + " años");
    }
}

