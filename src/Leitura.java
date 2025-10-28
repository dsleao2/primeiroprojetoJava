import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        // O Scanner é usado para fazer com que o sistema leia o que o usuário escrever.

        // System.in ele vai dizer que basicamente ele vai ficar rastreando se fiz alguma entrada pelo teclado.

        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite seu filme favorito");
        //nextLine() como faço para ler um texto, ele consegue ler o que digitei e armazenar na variavel filme
        String filme = leitura.nextLine();
        System.out.println("Qual o ano de lançamento?");
        int anoDeLancamento = leitura.nextInt();
        System.out.println("Diga sua avaliação para o filme:");
        double avaliacao = leitura.nextDouble();


        System.out.println(filme);
        System.out.println(anoDeLancamento);
        System.out.println(avaliacao);

    }
}
