public class MainSomaPares {
    static void main() {
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0){
                soma += i;
            }
        }
        System.out.println("A soma de todos os números pares é: " + soma);
    }
}
