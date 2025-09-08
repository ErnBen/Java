/*debara agrggar 5 cometarios explicando el contendiso de la clase. 
 Los comentariso corresponden a los bloques de código*/
package Evaluacion1;

public class Persona {
    private int cedula;
    private String nombre;
    private String apellido;

    // Constructor vacío
    public Persona() {
    }

    // Constructor con solo cédula
    public Persona(int c) {
        setCedula(c);
        nombre = "Desconocido";
        apellido = "desconocido";
    }

    // Constructor con todos los datos
    public Persona(int c, String n, String a) {
        setCedula(c);
        setNombre(n);
        setApellido(a);
    }

    // Setters con validaciones
    public void setCedula(int c) {
        if (c > 500000) cedula = c;
        else cedula = 500000; // o lanzar un mensaje
    }

    public void setNombre(String n) {
        if (n == null || n.equals("")) {
            System.out.println("Nombre no válido, se asignó 'Desconocido'");
            nombre = "Desconocido";
        } else nombre = n;
    }

    public void setApellido(String a) {
        if (a == null || a.equals("")) {
            System.out.println("Apellido no válido, se asignó 'desconocido'");
            apellido = "desconocido";
        } else apellido = a;
    }

    // Getters
    public int getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }

    // toString
    @Override
    public String toString() {
        return "Persona [cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
    }
}

	