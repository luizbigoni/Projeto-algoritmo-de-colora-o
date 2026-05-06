

public class TabelaCores {
    private final String[][] dados;

    public TabelaCores(int quantVertices){
        this.dados = new String[quantVertices][quantVertices];
        inicializar();
    }

    private void inicializar(){
        for (int linha = 0; linha < dados.length; linha++){
            for(int coluna = 0; coluna < dados.length; coluna++){
                dados[linha][coluna]="";
            }
        }
    }

    public void atribuirCor(int linha, int cor){
        dados[linha][cor-1] = String.valueOf(cor);
    }

    public void atribuirMarcacao(int linha, int cor){
        boolean posValida = linha >= 0 && linha <= dados.length && cor >= 1 && cor <= dados.length;

        if(posValida && dados[linha][cor-1].isEmpty()){
            dados[linha][cor-1]="X";
        }
    }

    public String getValor(int linha, int coluna){
        return dados[linha][coluna];
    }

    public int tamanho(){
        return dados.length;
    }
}
