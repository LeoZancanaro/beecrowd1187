
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] matriz = new double[12][12];
        char o = sc.next().charAt(0);
        double soma = 0;

        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                matriz[i][j] = sc.nextDouble();
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = (i + 1); j < 6; j++) {
                soma += matriz[i][j];
            }
        }
        
        for (int i = 0; i < 5; i++) {
            for (int j = 6; j <= (10 - i); j++) {
                soma += matriz[i][j];
            }
        }

        if (o == 'S') {
            System.out.printf("%.1f%n", soma);
        } else if (o == 'M') {
            double media = soma / 30.0;
            System.out.printf("%.1f%n", media);
        }
    }
}
