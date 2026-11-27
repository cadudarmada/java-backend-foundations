package modulo04_map_set.ex01_presenca;

import java.util.HashSet;
import java.util.Set;

public class Presenca {

    private Set<String> cpfsPresentes = new HashSet<>();

    public void registrarEntrada(String cpf){

        if (cpf == null || cpf.trim().isEmpty()){
            throw new IllegalArgumentException("O cpf enviado é inválido, ele não pode ser nulo ou vazio.");
        }

        if (cpfsPresentes.add(cpf)){
            System.out.println("Entrada registrada para o CPF: " + cpf);
        }else {
            System.out.println("Entrada para o CPF: " + cpf + " já foi registrada no evento.");
        }
    }

    public void exibirRelatorio(){
        System.out.println("O numero de pessoas no evento é: " + cpfsPresentes.size());

        for (String cpf: cpfsPresentes){
            System.out.println("CPF: " + cpf);
        }
    }
}
