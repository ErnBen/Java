package Evaluacion2;

public class Ejercicio7  {
    public static void main(String[] args) {
        Estudiante est = new Estudiante("Andrés", 20, "Ingeniería");
        est.presentarse();
    }
}

class  Usuario {
    String nombre;
    int edad;

    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void presentarse() {
        System.out.println("Hola, soy " + nombre + " y tengo " + edad + " años.");
    }
}
