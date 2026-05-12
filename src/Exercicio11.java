import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] notas = new double[5];

        for (int i = 0; i < notas.length; i++){
            System.out.println("Digite a nota do " + (i+1) + "° aluno:");
            notas[i] = sc.nextDouble();
        }

        double soma = 0;

        for (int i = 0; i < notas.length; i++){
            soma = soma + notas[i];
        }
        double media = soma/ notas.length;

        if ( media >= 9){
            System.out.println("A media da turma é A");
        } else if ( media == 7 && media <= 8.9){
            System.out.println("A media da turma é B");
        } else if ( media == 5 && media <= 6.9){
            System.out.println("A media da turma é C");
        } else if ( media < 5 ){
            System.out.println("A media da turma é D");
        }

        sc.close();
    }
}
