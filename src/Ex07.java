void main() {

    Scanner sc = new Scanner(System.in);


    IO.println(" Digite um numero: ");


    int numero = sc.nextInt();

    int factorial = 1;
    int contador = numero;

    while (contador != 0) {
        factorial = factorial * contador;
        contador = contador - 1;

    }

    IO.println("O resultado de " + numero + " é = " + factorial);

}