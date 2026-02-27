import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Me fala sua senha rapaiz:");
        Scanner sc = new Scanner(System.in);
        int correta = 1234;
        int senha;

        do {
            senha = sc.nextInt();
            if (senha != correta){
                System.out.println("Senha errada parceiro, escreve de novo brow");
            } else {
                System.out.println("Acertou miseravi");
            }
        } while (senha != correta);
    }
}
