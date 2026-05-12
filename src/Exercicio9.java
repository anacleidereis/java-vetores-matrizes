public void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int [][] matriz = new int[3][3];

    for (int l = 0; l < matriz.length; l++) {
        for (int c = 0; c < matriz[l].length; c++) {
            System.out.println("Digite o numero da matriz [" + l + "," + c + "] :" );
            matriz[l][c] = sc.nextInt();
        }
    }
    int soma = 0;
    for (int l = 0; l < matriz.length; l++) {
        for (int c = 0; c < matriz.length; c++) {
            System.out.print(matriz[l][c] + " ");
            soma = soma + matriz[l][c];
        }
        System.out.println();
    }

    System.out.println("A soma de todos os elementos da matriz é: " + soma);

    sc.close();
}
