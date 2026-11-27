package modulo02_colecoes_listas.ex03_carrinho;

public class Main {
    public static void main(String[] args) {
        CarrinhoDeCompras carrinhoDeCompras = new CarrinhoDeCompras();

        carrinhoDeCompras.adicionarItem(new CursoOnline(25.0,"Python"));
        carrinhoDeCompras.adicionarItem(new CursoOnline(30.0,"Agentes de IA"));
        carrinhoDeCompras.adicionarItem(new ProdutoFisico("Bola",45.0,10.0));
        carrinhoDeCompras.adicionarItem(new ProdutoFisico("Mouse", 25.0, 15.0));

        carrinhoDeCompras.exibirResumo();
    }
}
