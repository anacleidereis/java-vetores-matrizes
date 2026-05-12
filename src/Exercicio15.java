import java.util.Arrays;
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao;
        int[] numeros = new int[3];
        boolean preenchido = false;

        do {
            System.out.println(" ");
            System.out.println("1 - Cadastrar valores em um vetor (3 posições)");
            System.out.println("2 - Mostrar todos os valores");
            System.out.println("3 - Mostrar o maior valor");
            System.out.println("4 - Ordenar os valores");
            System.out.println("5 - Finalizar");
            System.out.println("Escolha uma das opções acima:");
            opcao = sc.nextInt();

            switch (opcao){
                case 1:
                    for (int i =0; i< numeros.length; i++){
                        System.out.println("Digite o " + (i+1) + "° numero dos 3 necessario:");
                        numeros[i] = sc.nextInt();
                    }
                    preenchido = true;
                    break;
                case 2:
                    if (preenchido != true){
                        System.out.println("Cadastre os valores na opção 1 primeiro!");
                        break;
                    }
                    for (int i =0; i< numeros.length; i++){
                        System.out.print("[" + numeros[i] + "]");
                    }
                    break;

                case 3:
                    if (preenchido != true){
                        System.out.println("Cadastre os valores na opção 1 primeiro!");
                        break;
                    }
                    int maior = numeros[1];
                    for (int i =0; i< numeros.length; i++){
                        maior = Math.max(maior, numeros[i]);
                    }
                    System.out.println("O numero " + maior + " é o maior numero digitado desse vetor");
                    break;

                case 4:
                    if (preenchido != true){
                        System.out.println("Cadastre os valores na opção 1 primeiro!");
                        break;
                    }
                        Arrays.sort(numeros);
                        System.out.println(Arrays.toString(numeros));
                    break;

                case 5:
                    System.out.println("Você saiu!");
                    break;

                default:
                    System.out.println("Opção invalida!");
                    break;
            }

        } while (opcao != 5);

        sc.close();

    }

}
