import java.util.Scanner;

public class QST05 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Coloque um número inteiro: ");
        int n = in.nextInt();
        System.out.println("Coloque um segundo número inteiro: ");
        int n2 = in.nextInt();
        System.out.println("Coloque um terceiro número inteiro: ");
        int n3 = in.nextInt();

        if (n > n2 && n > n3) {
            System.out.println("O maior é: " + n);
        } else if (n2 > n && n2 > n3) { 
            System.out.println("O maior é: " + n2);
        } else if (n3 > n && n3 > n2) { 
            System.out.println("O maior é: " + n3);
        } else {
            System.out.println("Os três são iguais.");
        }
    }
}