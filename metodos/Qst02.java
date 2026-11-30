import java.util.Scanner;

public class Qst02 {
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
	    System.out.println("Qual o seu nível? ");
	    int level = in.nextInt();
	    System.out.println("Qual a sua quantidade de moedas? ");
	    int coins = in.nextInt();
	    System.out.println("Qual fase você quer acessar? 1 - 2 - 3");
	    int stage = in.nextInt();
		
		int minLevel = obterNivelMinimo(stage);
		int minCoins = obterMoedasNecessarias(stage);
		boolean accessAllowed = podeAcessar(level, coins, minLevel, minCoins);
		
		if(stage < 1 || stage > 3) {
		    System.out.println("Fase inválida");
		} else {
		    if (accessAllowed) {
		        System.out.println("Acesso permitido");
		    } else {
		        System.out.println("Acesso negado");
		    }
		}
	}
	
	static int obterNivelMinimo(int fase) { 
        if(fase == 1) {
            return 5;
        } else if (fase == 2) {
            return 10;
        } else if (fase == 3) {
            return 20;
        } else {
            return 0;
        }
	}
	
	static int obterMoedasNecessarias(int fase) {
	    if(fase == 1) {
            return 100;
        } else if (fase == 2) {
            return 500;
        } else if (fase == 3) {
            return 1000;
        } else {
            return 0;
        }
	}
	
	static boolean podeAcessar(int nivel, int moedas, int nivelMinimo, int moedasNecessarias) {
	    return (nivel >= nivelMinimo && moedas >= moedasNecessarias);
	}
}



