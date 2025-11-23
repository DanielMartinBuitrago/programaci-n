import java.util.Scanner;

public class Main{

    public static int ObtenerDoble(int numero){
        return (numero*2);
    }

    public static void main(String[] args){
        Scanner numero = new Scanner(System.in);
        System.out.println("Digite un numero: ");
        int numero1 = numero.nextInt();
        System.out.println(ObtenerDoble(numero1));


    }
}
