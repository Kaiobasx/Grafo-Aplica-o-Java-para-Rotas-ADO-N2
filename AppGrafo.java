import java.util.Scanner;

public class AppGrafo {

    public static void main(String[] args) {
        Grafo<String> grafo = new Grafo<>();

        String[] nos = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S",
                "T", "U", "V", "X" };
        for (String no : nos) {
            grafo.adicionaVertice(no);
        }

        adicionarAresta(grafo, 300, "A", "B");
        adicionarAresta(grafo, 317, "A", "X");
        adicionarAresta(grafo, 47, "B", "C");
        adicionarAresta(grafo, 62, "C", "D");
        adicionarAresta(grafo, 141, "C", "H");
        adicionarAresta(grafo, 8, "D", "E");
        adicionarAresta(grafo, 13, "D", "F");
        adicionarAresta(grafo, 230, "E", "G");
        adicionarAresta(grafo, 138, "H", "I");
        adicionarAresta(grafo, 153, "I", "J");
        adicionarAresta(grafo, 512, "J", "K");
        adicionarAresta(grafo, 135, "K", "L");
        adicionarAresta(grafo, 50, "L", "M");
        adicionarAresta(grafo, 187, "L", "N");
        adicionarAresta(grafo, 108, "N", "O");
        adicionarAresta(grafo, 82, "O", "P");
        adicionarAresta(grafo, 243, "O", "R");
        adicionarAresta(grafo, 215, "P", "Q");
        adicionarAresta(grafo, 97, "Q", "R");
        adicionarAresta(grafo, 33, "R", "S");
        adicionarAresta(grafo, 207, "S", "T");
        adicionarAresta(grafo, 38, "S", "V");
        adicionarAresta(grafo, 22, "T", "U");
        adicionarAresta(grafo, 210, "U", "V");
        adicionarAresta(grafo, 107, "U", "X");

        Scanner scanner = new Scanner(System.in);
        System.out.println("=====================================================");
        System.out.println(" Sistema de Rotas - Jardim Taquaral (Santo Amaro/SP)");
        System.out.println("=====================================================\n");

        System.out.print("Digite o ponto de Partida (Ex: A): ");
        String partida = scanner.nextLine().trim().toUpperCase();

        System.out.print("Digite o ponto de Chegada (Ex: P): ");
        String chegada = scanner.nextLine().trim().toUpperCase();

        System.out.println("\nCalculando as melhores rotas...\n");

        grafo.buscarMelhoresCaminhos(partida, chegada);

        scanner.close();
    }

    private static void adicionarAresta(Grafo<String> grafo, int peso, String origem, String destino) {
        grafo.adicionaAresta(peso, origem, destino);
        grafo.adicionaAresta(peso, destino, origem);
    }
}