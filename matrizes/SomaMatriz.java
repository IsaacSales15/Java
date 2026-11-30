import java.util.*;

class SomaMatriz {
    public static void main(String[] args) {
        int[][] array = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println(" ");
        }

        int soma = 0;

        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                soma += array[i][j];
            }
        }
        System.out.println("Soma: " + soma);

        int somaDiagonal = 0;
        for(int i = 0; i < array.length; i++) {
            for(int j = 0; j < array[i].length; j++) {
                if (i == j) {
                    somaDiagonal += array[i][j];
                }
            }
        }
        System.out.println("Soma Diagonal: " + somaDiagonal);

        int somaPares = 0;
            for(int i = 0; i < array.length; i++) {
                for(int j = 0; j < array[i].length; j++) {
                    if (array[i][j] % 2 == 0) {
                        somaPares += array[i][j];
                    }
                }
            }

             System.out.println("Soma Pares: " + somaPares);
        }
        
    }

