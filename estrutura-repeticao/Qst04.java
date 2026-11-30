import java.util.*;

// 4 - Faça um programa que peça um número ao usuário e exiba a tabuada desse número de 1 a 10.

public class Qst04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int tab = 0;
        
        System.out.print("Coloque um número: ");
        int num = in.nextInt();
        
        for(int i = 1; i <= 10; i++) {
            tab = num * i;
            System.out.println("Tabuada: " + tab);
        }
    }
}