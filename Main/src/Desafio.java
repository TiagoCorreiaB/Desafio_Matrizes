import java.util.Arrays;
import java.util.Scanner;

public class Desafio {

    public static int verifRespostaValor(Scanner scan) {
        int resposta;
        while (true) {
            if (scan.hasNextInt()) {
                resposta = scan.nextInt();

                if (resposta == 0 || resposta == 1) {
                    return resposta;
                } else {
                    System.out.print("Digite apenas 0 ou 1: ");
                }

            } else {
                System.out.print("Entrada inválida, digite um número: ");
                scan.next();
            }
        }
    }

    public static int verifInt(Scanner scan){
        while (true) {
            if (scan.hasNextInt()) {
                return scan.nextInt();
            } else {
                System.out.print("Entrada inválida, digite um número: ");
                scan.next();
            }
        }
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite a quantidade de Linhas: ");
        int linhas = verifInt(scan);

        System.out.print("Digite a quantidade de Colunas: ");
        int colunas = verifInt(scan);

        int[][] matriz = new int[linhas][colunas];
        boolean[] temZeroLin = new boolean[linhas];
        boolean[] temZeroCol = new boolean[colunas];

        for (int i = 0; i < linhas; i++){
            for (int j = 0; j < colunas; j++){

                System.out.printf("Digite o valor para [%d][%d]: ", i, j);
                int valor = verifRespostaValor(scan);

                //Verificação
                if (valor == 0) {
                    temZeroLin[i] = true;
                    temZeroCol[j] = true;
                }

                matriz[i][j] = valor;
            }
        }

        // Modificação
        for (int i = 0; i < linhas; i++){
            for (int j = 0; j < colunas; j++) {
                if (temZeroLin[i] || temZeroCol[j]) {
                    matriz[i][j] = 0;
                }
            }
        }

        // Saída
        System.out.println("Linha e coluna zeradas:");
        for (int[] linha : matriz) {
            System.out.println(Arrays.toString(linha));
        }

        scan.close();
    }
}