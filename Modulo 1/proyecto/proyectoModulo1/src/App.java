import java.util.Scanner;

public class App {

    static String nombre;
    static double nota1;
    static double nota2;
    static double nota3;

    public static void main(String[] args) throws Exception {

         var input = new Scanner(System.in);
         int opcion;

        System.out.println("---- Sistema de registro de Estudiantes  ----");

        do{
            
            System.out.print("1. Registrar datos de un estudiante. ");
            System.out.print("2. Mostrar datos del estudiante actual. ");
            System.out.print("3. Calcular promedio de notas del estudiante actual.  ");
            System.out.print("4. Limpira datos del estudiante actual. ");
            System.out.print("0. Salir. ");
            System.out.println();
            System.out.print("ingresa su opcion:  ");

            opcion = input.nextInt();
            input.nextLine();

            switch (opcion) {
                case 1:

                    registrarDatosEstudiante(input);
                    
                    break;

                    case 2:
                    if (nombre ==null || nombre.isEmpty()) {
                        System.out.println("El input está vacio, no Estudiantes para mostrar.");
                        registrarDatosEstudiante(input);
                        
                    }else{

                    mostrarDatosEstudiante();
                    }
                    
                    break;
                    case 3:
                        if (nombre ==null || nombre.isEmpty()) {
                        System.out.println("No  existe ningun estudiante. Registrar Estudiante");
                        registrarDatosEstudiante(input);
                        
                    }else{

                    calcularPromedioEstudiante(input);
                    }

                    break;
                    case 4:

                    limpiarDatos();
                    break;
            
                default:
                    break;
            }
            
            
        }while (opcion!=0);
        System.out.println("********Saliendo del programa**********");
            
            
        
    }

    private static void limpiarDatos() {
        nombre = null;
        nota1 = 0;
        nota2 = 0;
        nota3 = 0;
        System.out.print("Datos del estudiante elimindados\n");

        if (nombre == null || nombre.isEmpty()) {
            System.out.println("No hay datos registrados, por favor registrar un estudiante primero.\n");
            
        } else {

            mostrarDatosEstudiante();
        }
    }

    private static void calcularPromedioEstudiante(Scanner input) {

        var promedio = (nota1 + nota2 + nota3) / 3;

        System.out.printf("- Primera nota: %.2f%n", nota1);
        System.out.printf("- Segunda nota: %.2f%n", nota2);
        System.out.printf("- Tercera nota: %.2f%n", nota3);
        System.out.printf("-----------------------%n");
        System.out.printf("Su Promedio es: %.2f%n", promedio);

        String anioAprobado = (promedio >= 3.5) ? "aprobado" : "reprobado";

        System.out.printf("El estudiante : %s%n", anioAprobado);

    }

    private static void mostrarDatosEstudiante() {

        System.out.printf("Nombre del estudiante: %s%n", nombre);
        System.out.printf("- Primera nota: %.2f%n", nota1);
        System.out.printf("- Segunda nota: %.2f%n", nota2);
        System.out.printf("- Tercera nota: %.2f%n", nota3);

    }

    private static void registrarDatosEstudiante(Scanner input) {

        System.out.print("Ingrese el nombre del estudiante: ");
        nombre = input.next();

       

        System.out.print("Ingrese la nota 1: ");
        nota1 = input.nextDouble();

        System.out.print("Ingrese la nota 2: ");
        nota2 = input.nextDouble();

        System.out.print("Ingrese la nora 3: ");
        nota3 = input.nextDouble();

        input.nextLine();

    }
}
