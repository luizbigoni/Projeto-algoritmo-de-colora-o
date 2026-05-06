import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Grafo {
    private final List<Vertice> vertices;

    public Grafo(){
        this.vertices = new ArrayList<>();
    }

    public void adicionarVertice(String nome){
        String nomeTratado = tratarNome(nome);
        boolean podeAdicionar = !nomeTratado.isEmpty() && buscarVertice(nomeTratado) == null;

        if(podeAdicionar){
            vertices.add(new Vertice(nomeTratado));
        }
    }

    public void adicionarRelacao(String origem, String destino){
        Vertice verticeOrigem = buscarVertice(origem);
        Vertice verticeDestino = buscarVertice(destino);

        boolean relacaoValida = verticeOrigem != null && verticeDestino != null;

        if(relacaoValida){
            verticeOrigem.adicionarVizinho(verticeDestino);
            verticeDestino.adicionarVizinho(verticeOrigem);
        }
    }

    public List<Vertice> getVertices() {
        return Collections.unmodifiableList(vertices);
    }

    public int quantidadeVertices() {
        return vertices.size();
    }

    public boolean possuiVerticeSemCor(){
        boolean encontrou = false;
        int indice = 0;

        while(indice < vertices.size() && !encontrou){
            encontrou = !vertices.get(indice).estaColorido();
            indice++;
        }
        return encontrou;
    }

    public Vertice buscarMaiorGrauSemCor(){
        Vertice maior = null;

        for(Vertice vertice : vertices){
            boolean candidato = !vertice.estaColorido();

            if(candidato && maior == null) {
                maior = vertice;
            } else if(candidato && deveTrocarMaior(maior, vertice)){
                maior = vertice;
            }
        }
        return maior;
    }

    public int indiceDe(Vertice vertice) {
        return vertices.indexOf(vertice);
    }


    private boolean deveTrocarMaior(Vertice atualMaior, Vertice candidato){
        boolean grauMaior = candidato.getGrau() > atualMaior.getGrau();
        boolean mesmoGrauNomeMenor = candidato.getGrau() == atualMaior.getGrau() && candidato.getNome().compareToIgnoreCase(atualMaior.getNome()) < 0;

        return grauMaior || mesmoGrauNomeMenor;
    }

    private String tratarNome(String nome){
        String tratado = "";

        if(nome != null){
            tratado = nome.trim().toUpperCase();
        }
        return tratado;
    }

    public Vertice buscarVertice(String nome){
        String nomeTratado = tratarNome(nome);
        Vertice encontrado = null;
        int indice = 0;

        while(indice < vertices.size() && encontrado == null){
            Vertice atual = vertices.get(indice);

            if(atual.getNome().equalsIgnoreCase(nomeTratado)){
                encontrado = atual;
            }
            indice++;
        }
        return encontrado;
    }
}
