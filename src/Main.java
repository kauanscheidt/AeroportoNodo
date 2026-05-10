import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Aeroporto aeroporto = new Aeroporto();
        Random random = new Random();

        int tempoTotal = 30;

        for (int tempo = 1; tempo <= tempoTotal; tempo++) {
            System.out.println("\n=== UNIDADE DE TEMPO " + tempo + " ===");

            int qtdPouso = random.nextInt(3);
            for (int i = 0; i < qtdPouso; i++) {
                int combustivel = random.nextInt(20) + 1;
                aeroporto.addAterrissagem(combustivel, tempo);
            }

            int qtdDecolagem = random.nextInt(3);
            for (int i = 0; i < qtdDecolagem; i++) {
                aeroporto.addDecolagem(tempo);
            }


            aeroporto.usarPista(1, tempo);
            aeroporto.usarPista(2, tempo);

            aeroporto.gastarCombustivel();

            aeroporto.mostrar();
        }
    }
}