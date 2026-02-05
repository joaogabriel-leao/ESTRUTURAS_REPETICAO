import java.util.Scanner;

public class MainSubindoDegrau {
    static void main() {
        System.out.println("Digite a quantidade de degraus : ");
        Scanner leitura = new Scanner(System.in);
        int qtdDegrau = leitura.nextInt();
        for (int i = 1; i <= qtdDegrau; i++) {
            System.out.printf("Subindo o degrau %d \n",i);
            if (i == qtdDegrau) {
                System.out.println("Você chegou ao topo !");
            }
        }
        leitura.close();
    }
}
