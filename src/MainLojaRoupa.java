public class MainLojaRoupa {
    static void main() {
        int[] valoresDaLoja = {10,20,30,40,50,60,85};

        int total = 0;
        for (int valor : valoresDaLoja){
            total += valor;
        }
        System.out.println("Valor total dos produtos : " + total);
    }
}
