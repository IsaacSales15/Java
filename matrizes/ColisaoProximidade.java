import java.util.Random;

/*
Faça um programa que gere uma matriz 10 × 10 representando o mapa de um jogo, 
onde cada célula pode assumir um dos seguintes estados: 
• 0 – Vazio 
• 1 – Bomba 
• 2 – Início 
• 3 – Fim 
Regras de geração do mapa: 1. A matriz deve conter exatamente 1 ponto de início (2) e 1 ponto de fim (3), 
posicionados em coordenadas distintas (não adjacentes entre si). 
2. As demais posições devem ser preenchidas aleatoriamente com 0 (vazio) ou 1 (bomba). 
O programa deverá: 
1. Ler as coordenadas x (linha) e y (coluna) da posição atual do jogador (valores de 0 a 9). 
2. Verificar a posição escolhida e os 8 pontos adjacentes a ela (horizontal, vertical e diagonais), 
informando: o Se o jogador atingiu uma bomba ou chegou ao fim na coordenada (x, y); 
o Quantas bombas existem ao redor (nos 8 vizinhos válidos); 
o Se o ponto de fim (3) está em alguma das posições adjacentes.  
*/


class ColisaoProximidade {
    public static void main(String[] args) {
        int[][] mapa = gerarMapa();
    }

    static int[][] gerarMapa() {
        int[][] mapa = new int[10][10];
        Random random = new Random();

        int inicioX = random.nextInt(10);
        int inicioY = random.nextInt(10);

        int fimX, fimY;
        do {
            fimX = random.nextInt(10);
            fimY = random.nextInt(10);
        } while (Math.abs(inicioX - fimX) <= 1 && Math.abs(inicioY - fimY) <= 1);

        for(int i = 0; i < 10; i++) {
            for(int j = 0; j < 10; j++) {
                boolean val = random.nextBoolean();
                if(val == true) {
                    mapa[i][j] = 1;
                } else {
                    mapa[i][j] = 0;
                }
            }
        }

        mapa[inicioX][inicioY] = 2;
        mapa[fimX][fimY] = 3;

        return mapa;
    }
}