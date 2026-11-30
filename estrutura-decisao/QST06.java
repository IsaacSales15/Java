import java.util.Scanner;

public class QST06 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Digite o valor total da compra: R$ ");
        double valorOriginal = in.nextDouble();

        double percentualDesconto = 0.0;

        if (valorOriginal >= 200.0) {
            percentualDesconto = 0.15;
        } else if (valorOriginal >= 100.0) {
            percentualDesconto = 0.10;
        } else {
            percentualDesconto = 0.0;
        }

        double valorDesconto = valorOriginal * percentualDesconto;
        double valorFinal = valorOriginal - valorDesconto;
        
        System.out.println("Valor original: R$" + valorOriginal);
        System.out.println("Desconto concedido: R$" +valorDesconto);
        System.out.println("Valor final a pagar: R$" + valorFinal);
    }
}