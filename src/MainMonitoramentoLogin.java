import java.util.Scanner;

public class MainMonitoramentoLogin {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String senhaCorreta = "123456";

        for (int tentativas = 3; tentativas > 0; tentativas--) {
            System.out.println("Digite sua senha : ");
            String senha = scanner.nextLine();

            if (senha.equals(senhaCorreta)){
                System.out.println("Senha Correta. Acesso concedido");
                break;
            }else if (tentativas > 1){
                System.out.printf("Senha incorreta. Você tem %d tentativas restantes \n",tentativas - 1);
            } else{
                System.out.println("Conta bloqueada temporariamente !!!");
            }
        }
        scanner.close();
    }
}
