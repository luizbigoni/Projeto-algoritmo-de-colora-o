import java.util.*;

public class ColorirGrafo {
    private final Grafo grafo;
    private final TabelaCores tabelaCores;
    private final Queue<Vertice> fila;
    private final List<String> passoAPassoFila;

    public ColorirGrafo(Grafo grafo, ImpressoraConsole impressora){
        this.grafo = grafo;
        this.tabelaCores = new TabelaCores(grafo.quantidadeVertices());
        this.fila = new LinkedList<>();
        this.passoAPassoFila = new ArrayList<>();
    }

    //cerebro da brincadeira
    public TabelaCores executar(){
        while(grafo.possuiVerticeSemCor()){
            escolherNovoPilotoQuandoNecessario(); //apenas se for necessario
            executarProximoMovimentoDaFila();
        }
        return tabelaCores;
    }


    private void escolherNovoPilotoQuandoNecessario(){
        if (fila.isEmpty()) {
            Vertice piloto = grafo.buscarMaiorGrauSemCor();

            if (piloto != null) {
                fila.add(piloto);
                passoAPassoFila.add("Novo piloto escolhido: " + piloto.getNome()
                        + " | grau: " + piloto.getGrau());
                registrarFila();
            }
        }
    }
    private void registrarFila() {
        StringBuilder texto = new StringBuilder("Fila: ");

        if (fila.isEmpty()) {
            texto.append("vazia");
        } else {
            int posicao = 0;

            for (Vertice vertice : fila) {
                if (posicao > 0) {
                    texto.append(" - ");
                }
                texto.append(vertice.getNome());
                posicao++;
            }
        }
        passoAPassoFila.add(texto.toString());
    }


    private void executarProximoMovimentoDaFila(){
        Vertice atual = fila.poll();

        if(atual != null && !atual.estaColorido()){
            //marcarCoresDosVizinhosColoridos(atual);

            int corDisponivel = selecionarCorDisponivel(atual);
            atual.setCor(corDisponivel);
            tabelaCores.atribuirCor(grafo.indiceDe(atual), corDisponivel);

            marcarRestricaoNosVizinhos(atual, corDisponivel);
            inserirVizinhosNaoColoridosNaFila(atual);

            passoAPassoFila.add("");
            passoAPassoFila.add("Vertice analisado: " + atual.getNome());
            passoAPassoFila.add("Cor atribuida: " + corDisponivel);
            registrarFila();
        }

    }
    private void marcarCoresDosVizinhosColoridos(Vertice atual){
        int linhaVertice = grafo.indiceDe(atual);

        for(Vertice vizinho : atual.getVizinhos()){
            if(vizinho.estaColorido()){
                tabelaCores.atribuirMarcacao(linhaVertice, vizinho.getCor());
            }
        }
    }
    private int selecionarCorDisponivel(Vertice atual){
        int cor = 1;
        boolean encontrou = false;
        int corDisponivel = 1;

        while (cor <= grafo.quantidadeVertices() && !encontrou) {
            if (podeUsarCor(atual, cor)) {
                encontrou = true;
                corDisponivel = cor;
            }
            cor++;
        }
        return corDisponivel;
    }
    private boolean podeUsarCor(Vertice atual, int cor){
        boolean podeUsar = true;
        int indice = 0;
        List<Vertice> vizinhos = atual.getVizinhos();

        while(indice < vizinhos.size() && podeUsar){
            Vertice vizinho = vizinhos.get(indice);
            if(vizinho.getCor() == cor){
                podeUsar = false;
            }
            indice++;
        }
        return podeUsar;
    }
    private void marcarRestricaoNosVizinhos(Vertice atual, int cor){
        for(Vertice vizinho : atual.getVizinhos()){
            tabelaCores.atribuirMarcacao(grafo.indiceDe(vizinho), cor);
        }
    }
    private void inserirVizinhosNaoColoridosNaFila(Vertice atual){
        List<Vertice> candidatos = new ArrayList<>();

        for (Vertice vizinho : atual.getVizinhos()) {
            boolean podeEntrar = !vizinho.estaColorido() && !fila.contains(vizinho) && !candidatos.contains(vizinho);

            if (podeEntrar) {
                candidatos.add(vizinho);
            }
        }

        candidatos.sort(Comparator
                .comparingInt(Vertice::getGrau).reversed()
                .thenComparing(Vertice::getNome));
        fila.addAll(candidatos);
    }


    public List<String> getPassoAPassoFila() {
        return Collections.unmodifiableList(passoAPassoFila);
    }
}
