package modulo01_oo_banco;

public class ContaPoupanca extends ContaBancaria{

    public ContaPoupanca(String titular, String numeroConta){
        super(titular,numeroConta);
    }

    public void renderJuros(double taxaPercentual){
        if(taxaPercentual > 0){
            double rendimento = super.getSaldo()*taxaPercentual;
            super.depositar(rendimento);
        }else {
            System.out.println("Operação inválida");
        }
    }
}
