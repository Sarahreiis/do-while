void main() {

    Scanner sc = new Scanner(System.in);


    IO.println("somadora");
    int i ;
    int somadora = 0;


    do {

        IO.println("Digite um numero para soma: (digite 0 para parar) ");
        i = sc.nextInt();
        somadora += i;

    }    while (i != 0);

    IO.println(somadora);







}