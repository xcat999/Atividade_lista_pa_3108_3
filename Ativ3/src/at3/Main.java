package at3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maior = Integer.MIN_VALUE;

        for (int i = 1; i <= 15; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int n = sc.nextInt();
            if (n > maior) {
                maior = n;
            }
        }

        System.out.println("Maior número: " + maior);
        sc.close();
    }
}