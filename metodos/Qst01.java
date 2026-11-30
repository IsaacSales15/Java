import java.util.Scanner;

public class Qst01 {
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    double[] score = new double[3];
	    double average = 0;
	    boolean approval = false;
	    
		for (int i = 0; i < score.length; i++) {
		    System.out.println( (i+1) + "° nota: ");
		    score[i] = in.nextDouble();
		}
		
		average = calcularMedia(score[0], score[1], score[2]);
		approval = verificarAprovacao(average);
		exibirResultado(average, approval);
		
	}
	
	static double calcularMedia(double n1, double n2, double n3) { 
		return (n1+n2+n3)/3;
	}
	
	static boolean verificarAprovacao(double media) {
	    if(media >= 7) {
	        return true;
	    } else {
	        return false;
	    }
	}
	
	static void exibirResultado(double media, boolean aprovado) {
	    if(aprovado) {
	        System.out.println("Aprovado!");
	        System.out.println("Média: " + media);
	    } else {
	        System.out.println("Reprovado!");
	        System.out.println("Média: " + media);
	    }
	}
}



