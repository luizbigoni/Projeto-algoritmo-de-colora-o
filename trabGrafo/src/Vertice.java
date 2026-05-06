
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Vertice {
    private final String nome;
    private final List<Vertice> vizinhos;
    private int cor;

    public Vertice(String nome){
        this.nome = nome;
        this.vizinhos = new ArrayList<>();
        this.cor = 0;
    }

    public String getNome() {
        return nome;
    }

    public List<Vertice> getVizinhos() {
        return Collections.unmodifiableList(vizinhos); //Ele cria uma "copia" da lista apenas para leitura, uma nova referência que impede qualquer modificação na lista original
    }

    public int getCor() {
        return cor;
    }

    public void setCor(int cor) {
        this.cor = cor;
    }

    public int getGrau(){
        return vizinhos.size();
    }

    public boolean estaColorido(){
        return cor != 0;
    }

    public void adicionarVizinho(Vertice vizinho){
        boolean vizinhoValido = vizinho != null && !vizinho.equals(this);
        boolean aindaNaoContemVizinho = vizinhoValido && !vizinhos.contains(vizinho);

        if(aindaNaoContemVizinho){
            vizinhos.add(vizinho);
        }
    }

    public String toString(){
        return nome;
    }

}
