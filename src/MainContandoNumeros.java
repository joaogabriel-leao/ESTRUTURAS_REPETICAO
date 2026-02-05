import java.util.Scanner;

public class MainContandoNumeros {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int contdPositivo = 0;
        int contdNegativo = 0;

        while (true){
            System.out.println("Digite um número (ou 'fim' para encerrar): ");
            String entrada = scanner.nextLine();
            if (entrada.equals("fim")){
                break;
            }
            int num = Integer.parseInt(entrada);
            if (num > 0){
                contdPositivo++;
            }else{
                contdNegativo++;
            }
        }

        System.out.println("Números positivos : " + contdPositivo);
        System.out.println("Números negativos : " + contdNegativo);
        scanner.close();
    }
}
