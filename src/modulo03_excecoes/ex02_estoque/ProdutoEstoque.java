package modulo03_excecoes.ex02_estoque;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public ProdutoEstoque(String nome, int quantidade) {
        if (nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O produto deve ter um nome");
        }
        if(quantidade < 0){
            throw new IllegalArgumentException("A quantidade do produto tem que ser maior que 0");
        }
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public void darBaixa(int quantidadeSolicitada){
        if (quantidadeSolicitada <= 0){
            throw new IllegalArgumentException("A quantidade do produto tem que ser maior que 0");
        }
        if (quantidadeSolicitada > this.quantidade){
            throw new EstoqueInsuficienteException("Estoque insuficiente para '" + this.nome + "'. Solicitado: " + quantidadeSolicitada + ", disponível: " + this.quantidade + ".");
        }
        this.quantidade -= quantidadeSolicitada;
    }
}
