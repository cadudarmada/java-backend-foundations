package modulo01_oo_banco;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaPoupanca("Carlos", "123"));
        contas.add(new ContaCorrente("Charlie", "321"));

        SeguroDeVida seg = new SeguroDeVida();

        CalculadorDeImpostos calc = new CalculadorDeImpostos();

        for(ContaBancaria conta: contas){
            conta.depositar(1000);
        }

        for(ContaBancaria conta: contas){
            if (conta instanceof ContaCorrente cp){
                calc.registrar(cp);
                System.out.println(calc.getTotalImposto());
            }
        }

        calc.registrar(seg);
        System.out.println(calc.getTotalImposto());
    }
}
