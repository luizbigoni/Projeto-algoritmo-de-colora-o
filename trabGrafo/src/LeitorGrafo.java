import java.util.Scanner;

public class LeitorGrafo {
    private final Scanner scanner;

    public LeitorGrafo(Scanner scanner){
        this.scanner = scanner;
    }

    public Grafo lerGrafo(){
        Grafo grafo = new Grafo();

        System.out.println("Digite os vertices separados por espaco:");
        String linhaVertices = scanner.nextLine();
        String[] nomesVertices = linhaVertices.trim().split("\\s+");

        for (String nome : nomesVertices) {
            grafo.adicionarVertice(nome);
        }

        System.out.println();
        System.out.println("Digite as relacoes dos vertices.");
        System.out.println("Exemplo: A B D");
        System.out.println("Digite FIM para encerrar.");
        System.out.println();

        boolean lendo = true;
        while (lendo) {
            String linha = scanner.nextLine().trim();

            if (linha.equalsIgnoreCase("FIM")) {
                lendo = false;
            } else if (!linha.isEmpty()) {
                processarLinhaRelacao(grafo, linha);
            }
        }
        return grafo;
    }

    private void processarLinhaRelacao(Grafo grafo, String linha){
        String[] partes = linha.split("\\s+");
        String origem = partes[0];

        for (int i = 1; i < partes.length; i++) {
            grafo.adicionarRelacao(origem, partes[i]);
        }
    }
}
