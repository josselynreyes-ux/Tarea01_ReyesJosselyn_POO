import java.util.Scanner;

public class primerejercicio {
    public static void main(String[] args) {

        Scanner producto = new Scanner(System.in);

        System.out.println("+++ BIENVENIDO A MERCADITO +++");
        /*Estoy en la clase de POO son las 12:10 y tengo mucha hambre y sueñito */

        System.out.println("Ingrese el tipo de producto plastico a llevar: ");
        String compra = producto.nextLine();

        System.out.println("Ingresa el precio del producto: ");
        double precio = producto.nextDouble();

        System.out.println("Ingresa la cantidad de productos que llevas: ");
        int cantidad = producto.nextInt();

        double precio_total = precio * cantidad;
        double precio_redondeado = Math.round(precio_total*100.0)/100.0;

        System.out.println("+++ DATOS DE LA COMPRA +++");
        System.out.println("Producto: " + compra);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Valor total a pagar: " + precio_redondeado);
        System.out.println("+++ GRACIAS POR SU COMPRA +++");

    }
}
