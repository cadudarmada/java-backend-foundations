package modulo02_colecoes_listas.ex03_carrinho;

public class CursoOnline implements Vendavel{

    private String nome;
    private double precoBase;

    public CursoOnline(double precoBase, String nome) {
        this.precoBase = precoBase;
        this.nome = nome;
    }

    @Override
    public double getPrecoFinal() {
        return precoBase * 0.90;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getCategoria() {
        return "[Curso]";
    }
}
