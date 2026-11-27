package modulo04_map_set.ex03_vagas;

import java.util.HashSet;
import java.util.Set;

public class Candidato {
    private String nome;
    private Set<String> habilidades = new HashSet<>();

    public Set<String> getHabilidades() {
        return habilidades;
    }

    public Candidato(String nome) {
        if (nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome;
    }

    public void adicionarHabilidades(String habilidade){
        if (habilidade == null || habilidade.trim().isEmpty()){
            throw new IllegalArgumentException("A habilidade adicionada não pode ser nula ou vazia.");
        }
        habilidades.add(habilidade.trim().toLowerCase());
    }
}
