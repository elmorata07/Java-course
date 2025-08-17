import java.util.Scanner;

public class calculadoraCompras {
    public static void main(String[] args) {
        final double TASA_iMPUESTO = 0.15d;
        
        Scanner sc = new Scanner(System.in);

        System.out.print("ingrese el precio Unitario del articulo: ");
        var precio_unitario = sc.nextDouble();

        System.out.print("Ingrese la antidad de articulos comprados: ");
        var cantidadArticulos=sc.nextInt();

        System.out.print("*****Metodo de pago****\n");
        System.out.print("****Solamente efectivo****\n");
        System.out.print("Ingrese la cantidad a pagar\n");
        var cantidadAPagar = sc.nextDouble();

        //controlador
        var subtotal = precio_unitario*cantidadArticulos;
        var montoImpuesto = subtotal*TASA_iMPUESTO;
        var totalCompra = subtotal+montoImpuesto;
        var cambioCliente = cantidadAPagar-totalCompra;

        //Salida
        System.out.println("********Resumen de compra********");
        System.out.printf("Subtotal :::::::::::: $%,.2f\n ", subtotal);
        System.out.printf("Impuesto :::::::::::: $%,.2f\n ",montoImpuesto);
        System.out.printf("Total de compra :::: $%,.2f\n ",totalCompra);
        System.out.printf("Cantidad pagada :::: $%,.2f\n ", cantidadAPagar);
        System.out.printf("Cambio ::::::::::::::$%,.2f\n ", cambioCliente);
        System.out.println("----------------------------------");
        System.out.println("     ¡Gracias por su compra!     ");
        sc.close();







    }
}
