void main() {


    IO.println("Digite seu numero");



    Scanner sc = new Scanner(System.in);


    int numero = sc.nextInt();
    int soma = 0;
    int contagem = 1;

    while (contagem <= numero) {

        soma += contagem;
        contagem++;










    }
    IO.println(" Resultado: " + soma);



}