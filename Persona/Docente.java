package Persona;

public class Docente extends Persona {
    
    private String asignatura;

    public Docente(String nombre, int edad, String asignatura) {
        super(nombre, edad);  
        this.asignatura = asignatura;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    @Override()
    public String presentarse() {
        return super.presentarse() + ", tengo " + getEdad() + " años y enseño " + getAsignatura() + ".";
    }
 
    
}
