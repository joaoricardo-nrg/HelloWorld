public class Aula16 {


    public static void main(String[] args) {
        int[] notas = {6,8,7,9,5};
        int resultado = 0;
        int media = 0;
        String turma = "Acorrentados";

        for (int nota : notas) {
            System.out.println(nota);
            resultado += nota;
        }
        media = resultado/notas.length;
        System.out.println(media);

        if (media >= 7) {
            System.out.println("Turma Aprovada");
        } else {
            System.out.println("Turma Reprovada");
        }

        System.out.println("Turma : "+turma+" | Media : "+media);
    }
}
