import java.util.Scanner;

public class MainFatorial {
    static void main() {
        System.out.println("Digite um número : ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int fatorial = 1;
        for (int i = 1; i <=  num ; i++) {
            fatorial *= i;
        }
        System.out.printf("O fatorial de %d é : %d",num,fatorial);
        scanner.close();
    }
}
