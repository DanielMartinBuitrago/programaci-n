import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner edad = new Scanner(System.in);
        System.out.println("dime tu edad");
        int edadInicial = edad.nextInt();


        if (edadInicial >=18) {
            System.out.println("eres mayor de edad ");
        }else  {
            System.out.println("eres menor de edad ");
        }


    }
}
