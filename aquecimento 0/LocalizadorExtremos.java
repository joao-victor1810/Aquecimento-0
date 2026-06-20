import java.util.Scanner;
import java.util.Random;


public class LocalizadorExtremos {


    public static void encontrarExtremos(int[] vetor) {
        if (vetor == null || vetor.length == 0) {
            System.out.println("O vetor está vazio. Não há extremos a calcular.");
            return;
        }

        int maior = vetor[0];
        int menor = vetor[0];
        long soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            int valorAtual = vetor[i];

            if (valorAtual > maior) {
                maior = valorAtual;
            }

            if (valorAtual < menor) {
                menor = valorAtual;
            }

            soma += valorAtual;
        }

        double media = (double) soma / vetor.length;

        System.out.println("\n--- Resultado ---");
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        System.out.println("Média aritmética: " + media);
    }

    public static void imprimirVetor(int[] vetor) {
        System.out.print("Vetor gerado: [");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Digite o tamanho do vetor: ");
        int tamanho = scanner.nextInt();

        while (tamanho <= 0) {
            System.out.print("O tamanho deve ser maior que zero. Tente novamente: ");
            tamanho = scanner.nextInt();
        }


        int limiteInferior = 0;
        int limiteSuperior = 100;

        int[] vetor = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {

            vetor[i] = limiteInferior + random.nextInt((limiteSuperior - limiteInferior) + 1);
        }

        imprimirVetor(vetor);
        encontrarExtremos(vetor);

        scanner.close();
    }
}
