/*Debera agregar 1 comentario explicado el contenido de la clase*/

/* 
 * La clase Alumno hereda de Persona y agrega atributos propios como 
 * la institución educativa y un arreglo de materias (Asignatura[]). 
 * Incluye varios constructores (vacío, con parámetros y heredados de la superclase),
 * además de los métodos getter y setter para manipular sus atributos.
 */
package Evaluacion1;

public class Alumno extends Persona {
    private String institucion;
    private Asignatura[] materias;

    // Constructor vacío
    public Alumno() {
        super();
    }

    // Constructor con institución y materias
    public Alumno(String institucion, Asignatura[] materias) {
        super();
        this.institucion = institucion;
        this.materias = materias;
    }

    // Constructor con datos de Persona
    public Alumno(int c, String n, String a) {
        super(c, n, a);
    }

    // Constructor con solo cédula
    public Alumno(int c) {
        super(c);
    }

    // Getters y Setters
    public String getInstitucion() { return institucion; }
    public void setInstitucion(String institucion) { this.institucion = institucion; }

    public Asignatura[] getMaterias() { return materias; }
    public void setMaterias(Asignatura[] materias) { this.materias = materias; }

    // toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(", Institucion=").append(institucion).append(", Materias=[");
        if (materias != null) {
            for (Asignatura a : materias) {
                sb.append(a.toString()).append("; ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

