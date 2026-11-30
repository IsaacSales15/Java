import java.util.Scanner;

public class QST09
{
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
		System.out.print("Digite a largura da imagem: ");
        int largura = in.nextInt();

        System.out.print("Digite a altura da imagem: ");
        int altura = in.nextInt();
		
		if (largura > altura) {
            System.out.println("Paisagem");
        } else if (altura > largura) {
            System.out.println("Retrato");
        } else {
            System.out.println("Quadrada");
        }
	}
}