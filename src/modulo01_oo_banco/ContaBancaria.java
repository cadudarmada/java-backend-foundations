package modulo01_oo_banco;

public abstract class ContaBancaria {

    private String numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, String numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void depositar(double valor){
        if (valor > 0){
            saldo += valor;
            System.out.println("Deposito feito com sucesso!");
            System.out.println("Saldo atual: " + getSaldo());
        }else {
            System.out.println("Deposito tem que ser maior que 0.");
        }
    }

    public boolean sacar(double valor){
        if(valor > 0 && valor <= saldo){
            saldo -= valor;
            System.out.println("Dinheiro sacado com sucesso.");
            System.out.println("Saldo atual: " + getSaldo());
            return true;
        }else {
            System.out.println("Você inseriu um valor errado ou não possui saldo em sua conta");
            return false;
        }
    }

    public void transferir(ContaBancaria destino, double valor){
        if (destino == null){
            System.out.println("A conta destino é inexistente");
            return;
        }if (this.sacar(valor)){ //estamos tentando sacar primeiro
            destino.depositar(valor);
        }else {
            System.out.println("Não foi possivel realisar a operação");
        }
    }
}
