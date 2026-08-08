
import java.util.Scanner;

public class ExercicioInverterNome {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ---- 1) Recebe o nome do usuário ----
        System.out.print("Digite um nome: ");
        String nome = scanner.nextLine();

        char[] vetor = nome.toCharArray();

        inverterVetor(vetor);

        // ---- 4) Exibe o resultado ----
        System.out.print("Nome invertido: ");
        exibirVetor(vetor);

        scanner.close();

    }

    public static void inverterVetor(char[] vetor) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio < fim) {
            char temp = vetor[inicio];
            vetor[inicio] = vetor[fim];
            vetor[fim] = temp;

            inicio++;
            fim--;


        }
    }

    public static void  exibirVetor(char[] vetor){
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
        }
        System.out.println();

    }




}


