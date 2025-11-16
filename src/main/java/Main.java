import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj rozmiar kwadratu: ");
        int rozmiar = scanner.nextInt();

        for (int i = 0; i < rozmiar; i++) {
            for (int j = 0; j < rozmiar; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }

        scanner.close();
    }
}