import java.util.Scanner;

public class QST10
{
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
		System.out.println("Escolha: 1 - Pedra | 2 - Papel | 3 - Tesoura");
        int j1 = in.nextInt();

        System.out.println("Jogador 2, escolha sua opção: ");
        int j2 = in.nextInt();
		
		if (j1 == j2) {
            System.out.println("Empate");
        } 
        else if ((j1 == 1 && j2 == 3) ||
                 (j1 == 3 && j2 == 2) ||
                 (j1 == 2 && j2 == 1)) {
            System.out.println("Jogador 1 venceu");
        } 
        else {
            System.out.println("Jogador 2 venceu");
        }
	}
}