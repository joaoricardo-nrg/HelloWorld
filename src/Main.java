public class Main {
    public static void main(String[] args) {
        // Projetos de Estudos - HelloWorld
        //parte 1
        for (int i = 1; i <= 10 ; i++) {
            System.out.println("7 X "+i+" = "+(7*i));
        };

        //parte 2
        String[] frutas = {"maçã", "banana", "laranja", "uva"};
        int i = 1;
        for (String fruta : frutas) {
            System.out.println(i+". "+fruta);
            i++;
        }

        //parte 3
        int n = 1;
        int total = 0;
        while (total < 50) {
            total += n;
            n++;
        }
        System.out.println("A soma ultrapassou 50 no número "+n+". Soma total: "+total);
    }

    public static void imprimirNumerosPares(int limite){
        for (int i = 2; i <= limite; i += 2) {
            System.out.println(i);
        }
    }
}
