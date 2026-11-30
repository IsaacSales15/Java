import java.util.*;

// 2 - Faça um programa para calcular equações do segundo grau N vezes. 
// O programa deve permitir ao usuário encerrá-lo mediante uma condição.
public class Qst02 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String cont;
        
        do {
            System.out.println("a: ");
            double a = in.nextDouble();
            System.out.println("b: ");
            double b = in.nextDouble();
            System.out.println("c: ");
            double c = in.nextDouble();
            
            double d = (b * b) - (4 * a * c);
            
            if(d > 0){
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);
                System.out.println("Existem duas raizes: x1 = " + x1 + " e x2 = " + x2);
            } else if(d == 0) {
                double x1 = -b / (2 * a);
                double x2 = x1;
                System.out.println("Existem duas raizes iguais: x1 = " + x1 + " e x2 = " + x2);      
            } else {
                System.out.println("Não possui raízes reais");
            }
            
            System.out.println("Deseja continuar? S - Sim, N - Nao");
            cont = in.next();
            
        } while (cont.equalsIgnoreCase("S"));
    }
}