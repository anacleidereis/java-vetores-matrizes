import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] matiz = new double[3][2];

        for (int l=0; l< matiz.length; l++){
            for (int c=0; c< matiz[l].length; c++) {
                System.out.println("Qual a nota da " + (c+1) + "° prova do " + (l+1) + "° aluno:");
                matiz[l][c] = sc.nextDouble();
            }
        }

        for (int l = 0; l < matiz.length; l++) {
            double soma = 0;

            for (int c = 0; c < matiz[l].length; c++) {
                soma = matiz[l][c] + soma;
            }

            double media = soma / matiz[l].length;
            System.out.println("A media do " + (l+1) + "° aluno é: " + media);
        }

        sc.close();

    }
}
