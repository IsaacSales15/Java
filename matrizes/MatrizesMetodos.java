/*
1 – Escreva 3 métodos em java que receberão um array de inteiros para

A ) calcular e retornar a média

B ) verificar e retornar o menor valor do array

C) calcular e retornar a soma dos termos do array;
*/
import java.util.Scanner;

public class MatrizesMetodos
{
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    int[] array = new int[3];
	    
	    
		for(int i = 0; i < array.length; i++) {
		    array[i] = in.nextInt();
		}
		
		returnAverage(array);
		returnMinValue(array);
		returnSumArray(array);
		
	}
	
	static void returnAverage(int[] array) {
	    int sum = 0;
	    
	    for(int y = 0; y < array.length; y++) {
	        sum += array[y];
	    }
	    
	    double result = (double) sum/array.length;
	    
	    System.out.println(result);
 	}
 	
	static void returnMinValue(int[] array) {
	    int min = array[0];
	    
	    for(int x = 0; x < array.length; x++) {
	        if(min < array[x]) {
	            min = array[x];
	        }
	    }
	    
	    System.out.println(min);
 	}
 
	static void returnSumArray(int[] array) {
	    int sum = 0;
	    
	    for(int z = 0; z < array.length; z++) {
	        sum += array[z];
	    }
	    
	    System.out.println(sum);
 	}
}