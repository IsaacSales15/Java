import java.util.Scanner;

public class QST08
{
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
		System.out.print("Digite o nível do jogador: ");
        int nivel = in.nextInt();

        System.out.print("Digite a quantidade de moedas: ");
        int moedas = in.nextInt();
		
		if (nivel >= 20 && moedas >= 50) {
            System.out.println("Acesso permitido");
        } else {
            System.out.println("Acesso negado");
        }
	}
}