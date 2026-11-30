import java.util.Random;

// 1 - Crie um array de inteiros de tamanho 10.
//Esse array deverá ser preenchido com números aleatórios gerados automaticamente pelo computador.

//após preencher o array:
//* - você deve percorre-lo e imprimir cada elemento na tela.
//* - você deve procurar o maior número
//* - você deve calcular a média dos números presentes no array.

public class Qst01
{
	public static void main(String[] args) {
		Random gerador = new Random();
		int numeroAleatorio = 0;
		int[] num = new int[10];
		
		for(int i = 0; i < num.length; i++) {
		    num[i] = gerador.nextInt(100);
		    System.out.println((i+1)+"° número: "+num[i]);
		}
		
		int max = num[0];
		int sum = 0;
		
		for(int y = 0; y < num.length; y++) {
		    if(max < num[y]) {
		        max = num[y];
		    }
		    
		    sum += num[y];
		}
		
		double med = (double) sum/num.length;
		
		System.out.println("Maior numero: " + max);
		System.out.println("Média: "+ med);
	}
}