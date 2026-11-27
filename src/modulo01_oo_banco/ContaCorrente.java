package modulo01_oo_banco;

public class ContaCorrente extends ContaBancaria implements Tributavel{

    public ContaCorrente(String titular, String numeroConta){
        super(titular, numeroConta);
    }

    @Override public boolean sacar(double valor){
        if(valor > 0 && valor + 2.50 <= super.getSaldo() ){
            return super.sacar(valor + 2.50);
        }else {
            System.out.println("Você inseriu um valor errado ou não possui saldo em sua conta");
            return false;
        }
    }

    @Override
    public double getValorImposto() {
        return getSaldo()*0.01;
    }
}
