import java.util.Scanner;

public class MainNomeValido {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String nome;
        do {
            System.out.println("Digite seu nome : ");
            nome = scanner.nextLine();
            if (nome.length() < 3){
                System.out.println("Nome inválido. Digite novamente");
            }
        } while(nome.length() < 3);

        System.out.printf("%s cadastrado(a)!!!",nome);
        scanner.close();
    }
}

