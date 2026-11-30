import java.util.Scanner;

public class Qst04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int[] score = new int[5];
        
        for (int i = 0; i < score.length; i++) {
            System.out.println("Pontuacao do " + (i + 1) + "° jogador: ");
            score[i] = in.nextInt();
        }
        
        calcularTotal(score);
        calcularMedia(score);
        maiorPontuacao(score);
        contarClassificados(score);

    }
    
    static void calcularTotal(int[] pontos) { 
        int sum = 0;
        for (int i = 0; i < pontos.length; i++) {
            sum += pontos[i];      
        }
        System.out.println("Total: " + sum);
    }
    
    static void calcularMedia(int[] pontos) {
        int sum = 0; 
        for (int i = 0; i < pontos.length; i++) {
            sum += pontos[i];      
        }
        
        double media = (double) sum / pontos.length;
        System.out.println("Média: " + media); 
    }
    
    static void maiorPontuacao(int[] pontos) {
        int max = pontos[0];
        
        for (int i = 1; i < pontos.length; i++) {
            if (pontos[i] > max) {
                max = pontos[i];
            }
        }
        
        System.out.println("Maior Pontuacao: " + max);
    }
    
    static void contarClassificados(int[] pontos) {
        int qnt = 0;
        
        for (int i = 0; i < pontos.length; i++) {
            if (pontos[i] >= 100) {
                qnt++;      
            }
        }
        
        System.out.println("Contagem de classificados: " + qnt);
    }
}