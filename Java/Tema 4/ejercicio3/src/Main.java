import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner nota = new Scanner(System.in);
        System.out.println("escribe la nota: ");
        int nota1 = nota.nextInt();

        switch (nota1) {
            case 1:
                System.out.println("suspenso");
                break;
            case 2:
                System.out.println("suspenso");
                break;
            case 3:
                System.out.println("suspenso");
                break;
            case 4:
                System.out.println("suspenso");
                break;
            case 5:
                System.out.println("aprobado");
                break;
            case 6:
                System.out.println("Bien");
                break;
            case 7:
                System.out.println("Notable");
                break;
            case 8:
                System.out.println("Notable");
                break;
            case 9:
                System.out.println("Sobresaliente");
                break;
            case 10:
                System.out.println("Sobresaliente");
                break;

        }
    }

}


