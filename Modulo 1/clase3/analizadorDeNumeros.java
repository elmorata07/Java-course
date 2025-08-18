import java.util.Scanner;

public class analizadorDeNumeros {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int input;

        System.out.println("*****Bienvenido******");

        do {

            System.out.println("--------------------------- Analizador de Números ---------------------------");
            System.out.print("1. Analizar un número. ");
            System.out.print("2. Generar secuencia de números ");
            System.out.print("0. Salir \n");
            System.out.print("por favor ingrese un numero: ");

            input = sc.nextInt();
            switch (input) {

                case 1:

                    System.out.print(" Has seleccionado :: 1. Analizar un número.\n");
                    System.out.print("por favor ingrese un numero entero a analizar: ");

                    int entero = sc.nextInt();

                    // analiza +o-

                    if (entero > 0) {
                        System.out.printf("El numero ingresado: %d Es positivo %n", entero);

                    } else {
                        System.out.printf("El numero ingresado: %d Es negativo %n", entero);
                    }

                    // pares o impares

                    if (entero % 2 == 0) {
                        System.out.printf("El numero ingresado: %d es par %n", entero);

                    } else {
                        System.out.printf("El numero ingresado: %d Es impar %n", entero);
                    }

                    // analiza el rango

                    if (entero <= 100) {

                        System.out.printf("El numero ingresado: %d Es Menor que 100 %n", entero);
                    } else {
                        System.out.printf("El numero ingresado: %d Es mayor que 100 %n", entero);

                    }

                    break;

                case 2:
                    System.out.print(" Has seleccionado :: 2. Generar secuencia de números\n");

                    System.out.print("por favor ingrese  el numero inicial: ");
                    int numeroInicial = sc.nextInt();
                    System.out.print("por favor ingrese  el numero final: ");
                    int numeroFinal = sc.nextInt();

                    System.out.println("¿Mostrar solo 'par' o 'impar'? ");
                    String seleccion = sc.next();

                    if (seleccion.equals("par")) {
                        if (numeroInicial % 2 != 0) {
                            numeroInicial++;
                        }
                            System.out.printf("Secuencia de numeros PARES entre %d y %d%n%n ", numeroInicial,numeroFinal);

                            for (int i = numeroInicial; i <= numeroFinal; i += 2) {

                                System.out.print(" [" + i + "] ");
                            }
                            System.out.println("\n");

                    } else if (seleccion.equals("impar")) {
                        if (numeroInicial % 2 == 0) {
                            numeroInicial++;

                        }
                        System.out.printf("Secuencia de numeros IMPARES entre %d y %d%n%n ", numeroInicial,numeroFinal);
                        for (int i = numeroInicial; i <= numeroFinal; i += 2) {

                            System.out.print(" [" + i + "] ");

                        }
                        System.out.println("\n");

                    }
                    break;
                case 0: 
                    System.out.println("Saliendo del programa !Adios¡");
                    break;
                default:
                System.out.println("Opcion invalida");

            }
            

        } while (input != 0);

        sc.close();

    }
}
