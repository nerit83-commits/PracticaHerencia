package Principal;

import java.util.*;
import Persona.*;

public class Main {
   
    
    public static void main(String[] args) {
       
       Persona estudiante1 = new Estudiante("Ana", 30, "Historia");
       System.out.println(estudiante1.presentarse());
       
       Persona estudiante2 = new Estudiante("Luis", 20, "Matemáticas");
       System.out.println(estudiante2.presentarse());

       Persona estudiante3 = new Estudiante("Carlos", 22, "Biología");
       System.out.println(estudiante3.presentarse());
       
       Persona docente1 = new Docente("María", 40, "Historia");
       System.out.println(docente1.presentarse());
        
       Persona docente2 = new Docente("Javier", 35, "Física");   
       System.out.println(docente2.presentarse());     
       
    }
}
