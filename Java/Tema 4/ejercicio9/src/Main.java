import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);
        System.out.println("Digite un número: ");
        int numero1 = numero.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero1 + " x " + i + " = " + numero1 * i);
        }
    }
}
