package Evaluacion1;

public class Asignatura {
    private int codigo;
    private String nombre;
    private int nota;

    // Constructor vacío
    public Asignatura() {
    }

    // Constructor con todos los atributos
    public Asignatura(int codigo, String nombre, int nota) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.nota = nota;
    }

    // Getters y Setters
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getNota() { return nota; }
    public void setNota(int nota) { this.nota = nota; }

    // toString
    @Override
    public String toString() {
        return "Asignatura [codigo=" + codigo + ", nombre=" + nombre + ", nota=" + nota + "]";
    }
}

