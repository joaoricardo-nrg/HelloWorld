public class ArrayEString {
    public static void main(String[] args) {
        String[] nomes = {"João", "Jose", "Maria", "Chiquinha", "Chaves"};

        for (String nome : nomes) {
            if (nome.equals("João")) {
                System.out.println("Tem João");
            }
            System.out.println(nome.toUpperCase());
        }

        System.out.println(nomes[0].length());


    }

}