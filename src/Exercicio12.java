import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] produto = new String[6];
        double[] valor = new double[6];

        for (int i = 0; i < produto.length; i++){
            System.out.println("Digite qual é o produto:");
            produto[i] = sc.nextLine();

            System.out.println("Digite o valor do produto:");
            valor[i] = sc.nextDouble();

            sc.nextLine();
        }

        ArrayList<String> listaProdutos = new ArrayList<>();

        //adicionando ao arraylist
        for (int i = 0; i < produto.length; i++){
            listaProdutos.add(produto[i] + " - R$ " + valor[i] );
        }

        //exibindo a lista de produtos
        System.out.println("Lista de produtos sem desconto:");
        for (int i = 0; i < produto.length; i++){
            System.out.println(listaProdutos.get(i));
        }

        double[] valorDesconto = new double[6];
        for (int i = 0; i < valorDesconto.length; i++){
            valorDesconto[i] = valor[i] - (valor[i]*0.10);
        }

        ArrayList<String> novalistaProdutos = new ArrayList<>();

        //adicionando ao arraylist
        for (int i = 0; i < produto.length; i++){
            novalistaProdutos.add(produto[i] + " - R$ " + valorDesconto[i] );
        }
        System.out.println(" ");
        System.out.println("Lista de produtos c/ 10% de desconto:");
        for (int i = 0; i < produto.length; i++){
            System.out.println(novalistaProdutos.get(i));
        }

        sc.close();

    }
}
