public class Qst03
{
	public static void main(String[] args) {
		
		// 1. Criando um array com 5 notas
		// Erro 1: declaração do array estava incorreta.
		int[] notas = {8, 7, 9, 6, 10};

		// 2. Calculando a média usando um loop
		// Erro 2: faltava espaço entre int e soma.
		int soma = 0;

		// Erro 3: o contador deveria ser menor que notas.length.
		// Erro 4: o contador deveria ser incrementado com i++.
		for (int i = 0; i < notas.length; i++) {
			// Erro 5: uso incorreto de parênteses e substituição da soma.
			soma += notas[i];
		}
		
		// Erro 6: faltava o ponto e vírgula no final da declaração.
		double media = soma / 5.0;
		System.out.println("Média: " + media);

		// 3. Encontrando o maior número
		// Erro 7: a atribuição estava incorreta (== e variável nota inexistente).
		int maior = notas[0];

		for (int i = 0; i < notas.length; i++) {
			if (notas[i] > maior) {
				maior = notas[i];
			}
		}
		
		// Erro adicional: notas[5] acessava uma posição inexistente.
		System.out.println("Maior nota: " + maior);
	}
}