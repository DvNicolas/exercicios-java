
     void main () {

        Scanner scanner = new Scanner(System.in);

         IO.println("Digite um número para ver sua tabuada: ");
        int numero = scanner.nextInt();

        int contador = 1;

         IO.println("\nTabuada do " + numero + ":");
         IO.println("---------------");


        while (contador <= 10) {
            IO.println(numero + " x " + contador + " = " + numero * contador);
            contador++;
        }


    }
