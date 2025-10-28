import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        // ja declara uma variavel chamada "I", ela vai iniciar com 0 e a segunda condição é até onde eu quero interar
       // i++ vai subir de um em um
        for (int i = 0; i < 3 ; i++) {
            System.out.println("Diga sua avaliação para o filme:");
            nota = leitura.nextDouble();
            mediaAvaliacao = mediaAvaliacao + nota;
        }

        System.out.println("Média de  avaliações " + mediaAvaliacao/3);
    }
}
