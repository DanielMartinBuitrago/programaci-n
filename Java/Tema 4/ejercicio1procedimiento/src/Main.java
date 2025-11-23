import java.util.Scanner;

public class Main{

    public static void nombre(String nombre){
        System.out.println("Hola, "+ nombre + ", ¡bienvenido a PSeInt!");

    }


    public static void main(String[] args){
        Scanner nombre = new Scanner(System.in);
        System.out.println("Ingrese el nombre: ");
        String nombre1 = nombre.nextLine();
        nombre(nombre1);




    }

}
