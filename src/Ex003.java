void main() {


    Scanner sc = new Scanner(System.in);


    IO.println("Tabuadada inteligente ");


    IO.println("\n");


    IO.println(" Digite seu número");


    int numero = sc.nextInt();


    int contador = 1;

    IO.println("\n a tabuada é :");

    while ( contador <= 10) {

        IO.println( numero + "x" + contador + "=" + numero * contador);


        contador++;






    }


    IO.println("A sua tabuada do : " + "\n" + numero + " está pronta");











}