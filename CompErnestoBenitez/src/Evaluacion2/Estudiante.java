package Evaluacion2;

class Estudiante extends Usuario {
    String carrera;

    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad);
        this.carrera = carrera;
    }

    // Puedes sobrescribir métodos si lo deseas
}