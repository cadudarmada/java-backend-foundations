package modulo02_colecoes_listas.ex03_carrinho;

public class ProdutoFisico implements Vendavel {

    private String nome;
    private double precoBase;
    private double frete;

    public ProdutoFisico(String nome, double precoBase, double frete){
        this.nome = nome;
        this.precoBase = precoBase;
        this.frete = frete;
    }

    @Override
    public double getPrecoFinal() {
        return precoBase + frete;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getCategoria() {
        return "[Produto]";
    }
}
