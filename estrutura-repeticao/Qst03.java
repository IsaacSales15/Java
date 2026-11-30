import java.util.*;

// 3 - Faça um programa em java que calcule a soma dos 100 primeiros números naturais, 
// considerando 1 o primeiro número. OBS: SEM USAR FÓRMULA DE PROGRESSÃO ARITMÉTICA!

public class Qst03 {
    public static void main(String[] args) {
        int sum = 0;
        
        for(int i = 1; i <= 100; i++) {
            sum += i;
        }
        
        System.out.println("dos 100 primeiros números naturais: " + sum);
    }
}