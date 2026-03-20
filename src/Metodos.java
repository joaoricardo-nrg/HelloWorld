public class Metodos {

    public static void main(String[] args) {
        double resultado = calcularMedia(8.5, 9.8);
        boolean comparacao = ehMaior(10, 7);
        System.out.println(resultado);
        System.out.println(comparacao);
        repetirTexto("João", 5);

    }

    public static double calcularMedia(double a, double b) {
        return (a+b)/2;
    }

    public static boolean ehMaior(int a, int b){
        if (a > b) {
            return true;
        }else {
            return false;
        }
    }

    public static void repetirTexto(String texto, int vezes){
        for (int i = 0; i < vezes; i++){
            System.out.println(texto);
        }
    }
}
