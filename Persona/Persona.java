package Persona;

public class Persona {
   private String nombre;
   private int edad; 
   private String direccion;
  

   public Persona(String nombre,int edad) {
       this.nombre = nombre;
       this.edad = edad;
   }

   public Persona(String nombre, int edad, String direccion) {
       this.nombre = nombre;
       this.edad = edad;
       this.direccion = direccion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    public int getEdad() {
        return edad;
    }

   
    // No aplica a todos los objetos Persona
    /*public void setDireccion(String direccion) {
    this.direccion = direccion;
    }
    public String getDireccion() {
    return direccion;
    }
    
   public String Presentarse() {
       return "Hola, mi nombre es " + nombre + " " + apellido + ", tengo " + edad + " años y vivo en " + direccion + ".";
   }    
    */

    public String presentarse() {
         return "Hola, mi nombre es " + nombre + " "; 
    }

}