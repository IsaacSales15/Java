import java.util.Scanner;

public class QST03 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Coloque um número inteiro: ");
        int n = in.nextInt();
        System.out.println("Coloque um segundo número inteiro: ");
        int n2 = in.nextInt();

        if (n > n2) {
            System.out.println(n + " é maior que " + n2);
        } else if (n < n2) {
            System.out.println(n2 + " é maior que " + n);
        }
        else {
            System.out.println(n + " e " + n2 + " são iguais.");
        }
    }
}