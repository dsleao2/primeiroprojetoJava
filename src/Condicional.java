public class Condicional {
    public static void main(String[] args) {
        int ano = 1986;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "Plus";

        if (ano >= 2022){
            System.out.println("Lançamento que os clientes estão curtindo");
        } else {
            System.out.println("Filme retro que vale a pena assistir!");
        }

        if(incluidoNoPlano == true || tipoPlano.equals("Plus")){
            System.out.println("Filme liberado");
        }else{
            System.out.println("Para assistir a este filme, vire premium");
        }
    }
}
