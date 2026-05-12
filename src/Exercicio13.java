import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite qual a tabuada você quer que seja exibida:");
        int numero = sc.nextInt();

        int[] tabuada = new int[10];

        for (int i = 0; i < tabuada.length; i++){
            tabuada[i] = numero*(i+1);
        }

        for (int i = 0; i < tabuada.length; i++){
            System.out.println(numero + " x " + (i+1) + " = " + tabuada[i]);
        }
    }
}
