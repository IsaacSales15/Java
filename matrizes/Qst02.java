import java.util.Scanner;

//2 - Crie um sistema que simule uma lista de pessoas convidadas para uma festa.
//Essa lista deve ser representada por um array de strings, onde cada elemento do array é o nome de uma pessoa convidada.

//Pergunte ao usuário qual seu nome. em seguida, verifique se o nome do usuário está presente na lista de convidados.
//Se estiver, exiba uma mensagem de boas-vindas;
//caso contrário, informe que o usuário não está na lista.

public class Qst02
{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String[] names = {"Amanda", "Beatriz", "Luisa", "Sara", "Letícia", "Andressa"};
		
		System.out.println("Digite o seu nome: ");
		String name = in.next();
		
		boolean found = false;
		
		for(int i = 0; i < names.length; i++) {
		    if(name.equalsIgnoreCase(names[i])) {
		        found = true;
		    }
		}
		
		if (found == true) {
		    System.out.println("Boas-vindas! " + name);
		} else {
		    System.out.println("Você não está na lista "+ name);
		}
	}
}