import java.util.Scanner;

public class QST04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Coloque a primeira nota: ");
        float n = in.nextFloat();
        System.out.println("Coloque a segunda nota: ");
        float n2 = in.nextFloat();
        
        float media = (n + n2)/2f;

        if (media >= 7f) {
            System.out.println("Aprovado");
        } else if (media >= 4f && media < 7f) {
            System.out.println("Avaliação Final");
        }
        else {
            System.out.println("Reprovado");
        }
    }
}