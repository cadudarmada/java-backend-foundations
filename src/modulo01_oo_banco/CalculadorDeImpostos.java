package modulo01_oo_banco;

public class CalculadorDeImpostos {
    private double totalImposto;

    public double getTotalImposto() {
        return totalImposto;
    }

    public void registrar(Tributavel item){
        totalImposto = totalImposto+ item.getValorImposto();
    }
}
