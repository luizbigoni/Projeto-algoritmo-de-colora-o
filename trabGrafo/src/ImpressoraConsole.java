import java.util.List;
import java.util.Queue;

public class ImpressoraConsole {
    private static final int LARGURA_COLUNA_VERTICE = 8;
    private static final int LARGURA_COLUNA_COR = 5;

    public void exibirTitulo(String titulo) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(titulo);
        System.out.println("==================================================");
    }

    public void exibirListaDeListas(Grafo grafo) {
        exibirTitulo("LISTA DE LISTAS DOS VERTICES");

        for (Vertice vertice : grafo.getVertices()) {
            System.out.print(vertice.getNome() + " -> [");

            for (int i = 0; i < vertice.getVizinhos().size(); i++) {
                System.out.print(vertice.getVizinhos().get(i).getNome());

                if (i < vertice.getVizinhos().size() - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("] | Grau: " + vertice.getGrau());
        }
    }

    public void exibirTabelaCores(Grafo grafo, TabelaCores tabelaCores) {
        System.out.println();
        System.out.println("Tabela de Cores:");
        System.out.println();

        imprimirCabecalhoTabela(tabelaCores);
        imprimirLinhaSeparadora(tabelaCores);

        for (int linha = 0; linha < grafo.quantidadeVertices(); linha++) {
            String nomeVertice = grafo.getVertices().get(linha).getNome();

            System.out.printf("%-" + LARGURA_COLUNA_VERTICE + "s", nomeVertice);

            for (int coluna = 0; coluna < tabelaCores.tamanho(); coluna++) {
                String valor = tabelaCores.getValor(linha, coluna);
                System.out.printf("| %3s ", valor);
            }

            System.out.println("|");
        }
    }

    private void imprimirCabecalhoTabela(TabelaCores tabelaCores) {
        System.out.printf("%-" + LARGURA_COLUNA_VERTICE + "s", "Vertice");

        for (int cor = 1; cor <= tabelaCores.tamanho(); cor++) {
            System.out.printf("| %3d ", cor);
        }

        System.out.println("|");
    }

    private void imprimirLinhaSeparadora(TabelaCores tabelaCores) {
        System.out.print("-".repeat(LARGURA_COLUNA_VERTICE));

        for (int cor = 1; cor <= tabelaCores.tamanho(); cor++) {
            System.out.print("+" + "-".repeat(LARGURA_COLUNA_COR));
        }

        System.out.println("+");
    }

    public void exibirFila(Queue<Vertice> fila) {
        System.out.print("Fila: ");

        if (fila.isEmpty()) {
            System.out.println("vazia");
        } else {
            int posicao = 0;

            for (Vertice vertice : fila) {
                if (posicao > 0) {
                    System.out.print(" - ");
                }

                System.out.print(vertice.getNome());
                posicao++;
            }

            System.out.println();
        }
    }

    public void exibirResultadoFinal(Grafo grafo, TabelaCores tabelaCores) {
        exibirTitulo("RESULTADO FINAL");
        exibirTabelaCores(grafo, tabelaCores);
    }

    public void exibirPassoAPassoFila(List<String> passos) {
        exibirTitulo("PASSO A PASSO DA FILA");

        for (String passo : passos) {
            System.out.println(passo);
        }
    }
}
