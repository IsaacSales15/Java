import java.util.Scanner;

public class QST01 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Coloque um número inteiro: ");
        int n = in.nextInt();

        if (n >= 1) {
            System.out.println(n + " é positivo.");
        } else if (n <= -1) {
            System.out.println(n + " é negativo.");
        }
        else {
            System.out.println(n + " é zero.");
        }
    }
}