import java.util.Scanner;

public class QST07
{
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
		System.out.println("Vida: ");
		int vida = in.nextInt();
		
		if (vida > 0) {
		    System.out.println("Continue jogando");
		} else if (vida < 0) {
		    System.out.println("Valor inválido");
		} else {
		    System.out.println("Game Over");
		}
	}
}