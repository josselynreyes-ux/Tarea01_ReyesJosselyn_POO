import java.util.Scanner;
public class segundoejercicio {
    public static void main(String[] args){

        Scanner cliente=new Scanner(System.in);

        System.out.println("+++ REGISTRO CLIENTES +++");
        System.out.println("Por favor ingrese sus datos:");

        System.out.println("Cedula: ");
        String cedula= cliente.nextLine();

        System.out.println("Nombre: ");
        String nombre= cliente.nextLine();

        System.out.println("Telefono: ");
        String telefono = cliente.nextLine();

        System.out.println("Email: ");
        String email= cliente.nextLine();

        if (cedula.trim().isEmpty()||nombre.trim().isEmpty()||telefono.trim().isEmpty()||email.trim().isEmpty()){
            System.out.println("NINGUN CAMPO PUEDE ESTAR VACIO O SOLO CON ESPACIOS.");
        }else{
            System.out.println("+++ DATOS DEL CLIENTE +++");
            System.out.println("CEDULA: "+cedula);
            System.out.println("NOMBRE: "+nombre);
            System.out.println("TELEFONO: "+telefono);
            System.out.println("EMAIL: "+email);
        }
    }
}
