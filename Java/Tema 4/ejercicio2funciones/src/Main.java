import java.util.Scanner;

public class Main {

    public static int area(int base, int altura){
        return (base*altura)/2;
    }

    public static void main(String[] args) {
        Scanner base = new Scanner(System.in);
        System.out.print("Ingresa el valor de la base: ");
        int base1 = base.nextInt();
        Scanner altura = new Scanner(System.in);
        System.out.print("Ingresa el valor de la altura: ");
        int altura1 = altura.nextInt();
        System.out.print(area(base1, altura1));


    }
}
