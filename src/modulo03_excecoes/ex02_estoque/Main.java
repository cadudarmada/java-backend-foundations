package modulo03_excecoes.ex02_estoque;

public class Main {
    public static void main(String[] args) {

        ProdutoEstoque teclado = new ProdutoEstoque("Teclado Mecânico", 5);

        try {
            teclado.darBaixa(3);
            teclado.darBaixa(4);
        } catch (EstoqueInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage() );
        } finally {
            System.out.println("Ainda temos no estoque: " + teclado.getQuantidade());
        }
    }
}
