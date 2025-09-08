package Evaluacion1;

public class TestAlumno {
    public static void main(String[] args) {
        // Inicializar un objeto Alumno
        Alumno alu1 = new Alumno(7854254, "Marcos", "Perez");

        // Cargar datos
        alu1.setInstitucion("S.N.P.P San Lorenzo");

        Asignatura[] materias = new Asignatura[3];
        materias[0] = new Asignatura(101, "Guaraní", 4);
        materias[1] = new Asignatura(102, "Metodología de la investigación", 5);
        materias[2] = new Asignatura(103, "Programación", 3);

        alu1.setMaterias(materias);

        // Imprimir datos con toString
        System.out.println(alu1);

        // O imprimirlos uno a uno
        System.out.println("Cédula: " + alu1.getCedula());
        System.out.println("Nombre: " + alu1.getNombre());
        System.out.println("Apellido: " + alu1.getApellido());
        System.out.println("Institución: " + alu1.getInstitucion());

        System.out.println("Materias:");
        for (Asignatura a : alu1.getMaterias()) {
            System.out.println("- " + a.getNombre() + " (Nota: " + a.getNota() + ")");
        }
    }
}
