import java.util.Scanner;

public class Simulador {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            Pet pet = new Pet();
            String mensagem = "A Pipoca está esperando você!";
            while (true) {
                mostrar(pet, mensagem);
                if (!teclado.hasNextLine()) {
                    break;
                }

                switch (teclado.nextLine().trim()) {
                    case "1" -> mensagem = pet.alimentar();
                    case "2" -> mensagem = pet.brincar();
                    case "3" -> mensagem = pet.descansar();
                    case "4" -> mensagem = pet.darBanho();
                    case "5" -> {
                        pet = new Pet();
                        mensagem = "Um novo dia para a Pipoca!";
                    }
                    case "0" -> {
                        System.out.println("Até logo! A Pipoca manda um au-au!");
                        return;
                    }
                    default -> mensagem = "Escolha uma opção de 0 a 5.";
                }
            }
        }
    }

    private static void mostrar(Pet pet, String mensagem) {
        System.out.println();
        System.out.println("====== PIPOCA ======");
        String olhos = pet.getHumor().equals("Com sono") ? "- -" : "o o";
        System.out.println("    __      __");
        System.out.println("   /  \\____/  \\");
        System.out.println("  |    " + olhos + "    |");
        System.out.println("   \\__  V  __/");
        System.out.println("      \\_w_/");
        System.out.println("Humor: " + pet.getHumor());
        System.out.println(mensagem);
        System.out.println();
        System.out.printf("Saciedade %3d%% | Energia %3d%%%n",
                pet.getSaciedade(), pet.getEnergia());
        System.out.printf("Alegria   %3d%% | Higiene %3d%%%n",
                pet.getAlegria(), pet.getHigiene());
        System.out.println();
        System.out.println("1. Alimentar  2. Brincar  3. Descansar");
        System.out.println("4. Dar banho  5. Recomeçar  0. Sair");
        System.out.print("Escolha: ");
    }
}
