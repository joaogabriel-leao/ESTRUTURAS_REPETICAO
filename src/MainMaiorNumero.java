import java.util.Scanner;

public class MainMaiorNumero {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite os números separados por espaço: ");
        String[] numerosStr = scanner.nextLine().split(" ");
        int maior = 0;

        for (String numStr : numerosStr) {
            int num = Integer.parseInt(numStr);
            if (num > maior){
                maior = num;
            }
        }
        System.out.println("O maior número é : " + maior);
        scanner.close();
    }
}
