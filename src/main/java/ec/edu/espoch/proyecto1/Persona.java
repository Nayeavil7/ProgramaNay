package ec.edu.espoch.proyecto1;

public class Persona {
   
    public String nombre;
    public String apellido;
    public int cedula;

    public Persona() {
    }
    public Persona(String nombre, String apellido, int cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
    }
    public String  imprimir () {
        System.out.println("Nombre:"+ nombre);
        System.out.println("Apellido:"+ apellido);
        System.out.println("Cedula:"+ cedula);
        return null;
    }
}
