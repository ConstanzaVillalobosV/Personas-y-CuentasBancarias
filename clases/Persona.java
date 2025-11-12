package clases;

public class Persona {
    //creacion de atributos
    private String nombre;
    private int edad; 
    
    //Constructores (poner nombre y edad)
    public Persona(String nombre, int edad){ //Esta info se le va 
        this.nombre = nombre;
        this.edad = edad;
    }

    //getters y setters
    public String getNombre() { 
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    //metodo para mostrar info
    public void despliegaInformacion(){ //esta vacio por lo que no va a devolver nada, este metodo no hace nada solo imprime informacion
        System.out.println("Nombre: "+ nombre + " |Edad: " + edad);
    }


}
