import java.util.Scanner;

public class Atv05
{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("Temperatura: ");
		float c = in.nextFloat();
		
		float f = c * 9/5+32;
		
		System.out.println("Temperatura em fahrenheit: " + f);
		
	}
}