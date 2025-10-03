import java.util.Scanner;
public class tercerejercicio {
    public static void main(String[] args){

        Scanner cuartel = new Scanner (System.in);

        System.out.println("+++ REGISTRO PARA EL CUARTEL +++");

        System.out.println("Datos del solicitante: ");
        System.out.println("Ingrese la edad: ");
        int edad = cuartel.nextInt();

        System.out.println("Ingrese la altura: ");
        double altura= cuartel.nextDouble();

        if(edad < 0 || altura <0){
            System.out.println("NO PUEDE INGRESAR DATOS NEGATIVOS.");
        } else if (edad < 18 || altura < 1.60) {
            System.out.println("NO CUMPLE CON LOS REQUISITOS.");
        }else{
            System.out.println("+++ SI CUMPLE CON LOS REQUISITOS +++");
        }

    }
}
/*Estoy en la clase de POO son las 12:12 hay que pedir deseooo.