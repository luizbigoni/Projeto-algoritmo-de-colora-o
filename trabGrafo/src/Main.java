import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ImpressoraConsole impressora = new ImpressoraConsole();
        LeitorGrafo leitor = new LeitorGrafo(scanner);

        Grafo grafo = leitor.lerGrafo();

        ColorirGrafo algoritmo = new ColorirGrafo(grafo, impressora);
        TabelaCores tabelaCores = algoritmo.executar();

        impressora.exibirResultadoFinal(grafo, tabelaCores);
        impressora.exibirPassoAPassoFila(algoritmo.getPassoAPassoFila());

        scanner.close();
    }
}