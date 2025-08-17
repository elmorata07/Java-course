import java.util.Scanner;

public class HolaMundo {
    public static void main(String[] args) {

        Scanner entrada =  new Scanner(System.in);

        System.out.print("ingrese el nombre: ");
        String nombre = entrada.nextLine();

        System.out.println("Hola Soy "+nombre+" y es te es mi primer programa en java");

        System.out.println("Estoy emocionado de aprender programacion con java");
        entrada.close();
    }

}
