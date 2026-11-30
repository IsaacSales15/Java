import java.util.Scanner;

public class Atv02
{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Informe o valor da conta: ");
		float v = in.nextFloat();
		System.out.println("Informe a quantidade de pessoas: ");
		int p = in.nextInt();
		
		float vp = v/p;
		System.out.println("valor: " + vp);
		
	}
}