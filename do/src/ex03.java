import java.util.Scanner;

public class ex03 {
    void main() {
        Scanner sc = new Scanner(System.in);

        int senha = 1234;

        do {
            IO.println("Digite uma senha");
            senha = sc.nextInt();
            if (senha != 1234) {
                IO.println("Senha incorreta. tente novamente");

            }}
        while (senha != 1234) ;
        IO.println("Acesso Permitido");



    }




}
