import java.util.Scanner;

public class Qst03 {
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
	    System.out.println("Valor do produto: ");
	    double value = in.nextDouble();
	    
	    double discount = calcularDesconto(value);
	    double finalValue = calcularValorFinal(value, discount);
	    exibirResumo(value, discount, finalValue);
	    
	}
	
	static double calcularDesconto(double valor) { 
        if (valor >= 100 && valor < 500) {
            return 0.05;
        } else if (valor >= 500) {
            return 0.10;
        }
        return 0;
	}
	
	static double calcularValorFinal(double valor, double desconto) {
        return valor - (valor * desconto);
	}
	
	static void exibirResumo(double valor, double desconto, double valorFinal) {
	    System.out.println("Valor: " + valor + ", desconto: " + (desconto * 100) + "% ," 
	    + " valor final: " + valorFinal);
	}
}



