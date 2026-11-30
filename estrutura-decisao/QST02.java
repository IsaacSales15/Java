import java.util.Scanner;

public class QST02 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Coloque um número inteiro: ");
        int n = in.nextInt();

        if (n%2 != 0) {
            System.out.println(n + " é ímpar");
        } else {
            System.out.println(n + " é par.");
        }
    }
}