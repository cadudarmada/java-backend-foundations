package modulo02_colecoes_listas.ex03_carrinho;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {

    private List<Vendavel> itens = new ArrayList<>();

    public void adicionarItem(Vendavel item){
        if (item != null){
            itens.add(item);
        }
    }

    public double calcularTotal(){
        double soma = 0;
        for(Vendavel item: itens){
            soma = soma + item.getPrecoFinal();
        }
        return soma;
    }

    public void exibirResumo(){
        int i = 1;
        for(Vendavel item: itens){
            System.out.println( item.getCategoria() + " Item " + i + ": " + item.getNome());
            i++;
        }
        System.out.println("Valor final: " + calcularTotal());
    }
}
