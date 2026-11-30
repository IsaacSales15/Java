import java.util.Scanner;

public class Atv03
{
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.println("x1: ");
		float x1 = in.nextFloat();
		System.out.println("x2: ");
		float x2 = in.nextFloat();
		System.out.println("y1: ");
		float y1 = in.nextFloat();
		System.out.println("y2: ");
		float y2 = in.nextFloat();
		
		double r = Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2));
		System.out.println("Resultado: " + r);
		
		
	}
}