import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String letra = sc.nextLine();
        while (!letra.equals("9")) {
            switch (letra) {
                case "a":
                    System.out.println("vocal ");
                    letra = sc.nextLine();
                    break;
                case "e":
                    System.out.println("vocal");
                    letra = sc.nextLine();
                    break;
                case "i":
                    System.out.println("vocal ");
                    letra = sc.nextLine();
                    break;
                case "o":
                    System.out.println("vocal");
                    letra = sc.nextLine();
                    break;
                case "u":
                    System.out.println("vocal ");
                    letra = sc.nextLine();
                    break;
                default:
                    System.out.println("consonante");
                    letra = sc.nextLine();
                    break;
            }
        }

    }
}
