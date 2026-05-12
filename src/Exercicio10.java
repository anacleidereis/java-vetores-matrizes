import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int [][] matriz = new int[4][4];

        for (int l = 0; l < matriz.length; l++){
            for (int c = 0; c < matriz[l].length; c++){
                System.out.println("Digite o numero da matriz [" + l + "," + c + "] :" );
                matriz[l][c] = sc.nextInt();
            }
        }

        for (int l=0; l < matriz.length; l++){
            for (int c=0; c < matriz.length; c++){
                if (l == c ){
                    System.out.print(matriz[l][c] + " " );
                } else {
                    System.out.print("0 " );
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
