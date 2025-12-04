public class Produto {
    private String descricao;
    private int tamanho;

    public Produto(String descricao, int tamanho) {}
    public double aumentarPreco(double precoAtual, double taxaAumento){
        double aumento = precoAtual * taxaAumento / 100;
        double precoAumentado = precoAtual + aumento;
        return precoAumentado;
    }
}



