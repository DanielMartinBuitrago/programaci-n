import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner numero1 = new Scanner(System.in);
        System.out.println("Escribe un número: ");
        int numero = numero1.nextInt();

        if (numero>100) {
            System.out.println("el número es grande");
        }
        else{
            System.out.println("el número es pequeño");
        }

    }
}
