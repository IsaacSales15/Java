import java.util.Scanner;

public class Atv01
{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Informe a altura: ");
		float h = in.nextFloat();
		
		System.out.println("Informe a largura: ");
		float l = in.nextFloat();
		
		float area = l * h;
		
		System.out.println("Àrea: " + area);
	}
}