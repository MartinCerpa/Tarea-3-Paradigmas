import java.util.List;
import java.util.Scanner;

class Estudiante {
    private String nombre;
    private String curso;
    private double nota;

    public Estudiante(String nombre, String curso, double nota) {
        this.nombre = nombre;
        this.curso = curso;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCurso() {
        return curso;
    }

    public double getNota() {
        return nota;
    }
}

public class CentroApoyo {
    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Estudiante> estudiantes = List.of(
            new Estudiante("ana", "base_datos", 6.2),
            new Estudiante("luis", "base_datos", 3.5),
            new Estudiante("maria", "base_datos", 4.8),

            new Estudiante("pedro", "paradigmas_programacion", 5.7),
            new Estudiante("camila", "paradigmas_programacion", 2.9),
            new Estudiante("martin", "paradigmas_programacion", 6.4),

            new Estudiante("benjamin", "algoritmos", 3.8),
            new Estudiante("sofia", "algoritmos", 5.1),
            new Estudiante("diego", "algoritmos", 4.0),

            new Estudiante("valentina", "programacion", 6.8),
            new Estudiante("tomas", "programacion", 3.2),
            new Estudiante("isidora", "programacion", 4.6),

            new Estudiante("javier", "fundamentos_computacion", 5.5),
            new Estudiante("constanza", "fundamentos_computacion", 2.7),
            new Estudiante("agustin", "fundamentos_computacion", 4.3),

            new Estudiante("francisca", "calculo_diferencial", 3.9),
            new Estudiante("matias", "calculo_diferencial", 5.9),
            new Estudiante("paula", "calculo_diferencial", 4.1),

            new Estudiante("sebastian", "calculo_integral", 6.0),
            new Estudiante("renata", "calculo_integral", 3.4),
            new Estudiante("ignacio", "calculo_integral", 4.9),

            new Estudiante("javiera", "fisica_general", 5.2),
            new Estudiante("vicente", "fisica_general", 2.5),
            new Estudiante("antonia", "fisica_general", 6.6),

            new Estudiante("cristobal", "fisica_experimental", 4.4),
            new Estudiante("daniela", "fisica_experimental", 3.1),
            new Estudiante("nicolas", "fisica_experimental", 5.8),

            new Estudiante("fernanda", "mecanica", 6.1),
            new Estudiante("gabriel", "mecanica", 3.6),
            new Estudiante("trinidad", "mecanica", 4.7)
    );

    public static boolean perteneceACurso(String nombre, String curso) {
        return estudiantes.stream()
                .filter(estudiante -> estudiante.getCurso().equalsIgnoreCase(curso))
                .anyMatch(estudiante -> estudiante.getNombre().equalsIgnoreCase(nombre));
    }

    public static boolean estaAprobado(String nombre) {
        return estudiantes.stream()
                .filter(estudiante -> estudiante.getNombre().equalsIgnoreCase(nombre))
                .anyMatch(estudiante -> estudiante.getNota() >= 4.0);
    }

    public static boolean estaReprobado(String nombre) {
        return estudiantes.stream()
                .filter(estudiante -> estudiante.getNombre().equalsIgnoreCase(nombre))
                .anyMatch(estudiante -> estudiante.getNota() < 4.0);
    }

    public static void listarEstudiantes() {
        System.out.println("Lista de estudiantes registrados:");
        System.out.println();

        estudiantes.stream().forEach(estudiante ->
                System.out.println("- " + estudiante.getNombre()));
    }

    public static void mostrarEstadoEstudiante() {
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = scanner.nextLine().trim();

        Estudiante estudianteEncontrado = estudiantes.stream()
                .filter(estudiante -> estudiante.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);

        if (estudianteEncontrado != null) {
            String estado = estudianteEncontrado.getNota() >= 4.0 ? "Aprobado" : "Reprobado";

            System.out.println("Nombre: " + estudianteEncontrado.getNombre());
            System.out.println("Curso: " + estudianteEncontrado.getCurso());
            System.out.println("Nota: " + estudianteEncontrado.getNota());
            System.out.println("Estado academico: " + estado);
        } else {
            System.out.println("No existe un estudiante con ese nombre.");
        }
    }

    public static void verificarPertenenciaCurso() {
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Ingrese el curso: ");
        String curso = scanner.nextLine().trim();

        if (perteneceACurso(nombre, curso)) {
            System.out.println(nombre + " pertenece al curso " + curso + ".");
        } else {
            System.out.println(nombre + " no pertenece al curso " + curso + ".");
        }
    }

    public static void calculadora() {
        System.out.print("Ingrese el primer numero: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        double numero2 = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ingrese la operacion (+, -, *, /): ");
        String operacion = scanner.nextLine();

        switch (operacion) {
            case "+":
                System.out.println("Resultado: " + (numero1 + numero2));
                break;
            case "-":
                System.out.println("Resultado: " + (numero1 - numero2));
                break;
            case "*":
                System.out.println("Resultado: " + (numero1 * numero2));
                break;
            case "/":
                if (numero2 == 0) {
                    System.out.println("No se puede dividir por cero.");
                } else {
                    System.out.println("Resultado: " + (numero1 / numero2));
                }
                break;
            default:
                System.out.println("Operacion invalida.");
                break;
        }
    }

    public static void menu() {
        int opcion;

        do {
            System.out.println();
            System.out.println("Centro de Apoyo Academico");
            System.out.println("1. Lista de estudiantes");
            System.out.println("2. Consultar estado de estudiante");
            System.out.println("3. Verificar pertenencia a curso");
            System.out.println("4. Calculadora");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    listarEstudiantes();
                    break;
                case 2:
                    mostrarEstadoEstudiante();
                    break;
                case 3:
                    verificarPertenenciaCurso();
                    break;
                case 4:
                    calculadora();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }
        } while (opcion != 5);
    }

    public static void main(String[] args) {
        menu();
    }
}
