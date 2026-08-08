
import java.util.Scanner;

public class ExercicioVetorVogais {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a quantidade de números do vetor: ");
        int n = scanner.nextInt();

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Digite o número " + (i + 1) + ": ");
            vetor[i] = scanner.nextInt();
        }

        ordenar(vetor);

        System.out.println("Vetor ordenado: ");
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i] + " ");
        }
        System.out.println();


        scanner.nextLine();

        System.out.println("Digite um nome: ");
        String nome = scanner.nextLine();

        int quantidadedeVogais = contarVogais(nome);

        System.out.println("A palavra \"" + nome + "\" possui " + quantidadedeVogais + "vogal(is).");

        scanner.close();


    }

    public static void ordenar(int[] vetor) {
        for (int i = 0; i < vetor.length - 1; i ++) {
            for (int j = 0; j < vetor.length - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j+ 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }

    public static int contarVogais(String texto) {
        int contador = 0;
        String textoMinusculo = texto.toLowerCase();

        for (int i = 0; i < textoMinusculo.length(); i++) {
            char caractere = textoMinusculo.charAt(i);
            if (caractere == 'a' || caractere == 'e' || caractere == 'i'
                || caractere == 'o' || caractere == 'u'){
                contador++;
            }
        }

        return contador;
    }




}







