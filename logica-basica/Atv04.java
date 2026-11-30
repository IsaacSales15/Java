import java.util.Scanner;

public class Atv04
{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Nome: ");
		String nome = in.next();
		
		System.out.println("Idade ");
		int idade = in.nextInt();
		
		int idadeMes = 12 * idade;
		
		System.out.println("Seu nome: " + nome +
		", Idade: " + idade + ", Idade em Meses: " + idadeMes);
		
	}
}