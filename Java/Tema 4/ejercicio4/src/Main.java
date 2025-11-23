import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner contraseña = new Scanner(System.in);
        System.out.println("Ingrese la contraseña del usuario: ");
        String N = contraseña.nextLine();
        String password ="admin123";

        if (N.equals(password)){
            System.out.println("es correcto");
        }else {
            System.out.println("no es correcto");
        }

    }
}
