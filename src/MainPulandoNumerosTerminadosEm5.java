import java.util.Scanner;

public class MainPulandoNumerosTerminadosEm5 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num = scanner.nextInt();

        for (int i = 1; i <= num ; i++) {
            if (i % 10 != 5){
                System.out.println(i);
            }
        }
        scanner.close();
    }

}
