package ec.edu.espoch.proyecto1;

public class Proyecto1 {

    public static void main(String[] args) {        
       Persona [] personas;
       personas = new Persona [3];
       
       personas [0] = new Persona("Pedro","Aguilar",2100);
       personas [1] = new Persona("Eimy","Romero",45798);
       personas [2] = new Persona("Marina","Ronquillo",45468);
       
       for(int i=0; i< personas.length; i++){
           personas[i].imprimir();
       }   
    }         
}
