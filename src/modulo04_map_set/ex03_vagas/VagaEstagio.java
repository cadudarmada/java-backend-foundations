package modulo04_map_set.ex03_vagas;

import java.util.HashSet;
import java.util.Set;

public class VagaEstagio {
    private String titulo;
    private Set<String> requisitos = new HashSet<>();

    public VagaEstagio(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()){
            throw new IllegalArgumentException("O titulo adicionado não pode ser nulo ou vazio.");
        }
        this.titulo = titulo;
    }

    public void adicionarRequisitos(String requisito){
        if (requisito == null || requisito.trim().isEmpty()){
            throw new IllegalArgumentException("A habilidade adicionada não pode ser nula ou vazia.");
        }
        requisitos.add(requisito.trim().toLowerCase());
    }

    public int conferirCandidato(Candidato pessoa){
        if (pessoa == null) {
            throw new IllegalArgumentException("Candidato não pode ser nulo.");
        }
        Set<String> habilidadesEmComum = new HashSet<>(requisitos);
        habilidadesEmComum.retainAll(pessoa.getHabilidades());
        return habilidadesEmComum.size();
    }

    public String faltaNoCandidato(Candidato pessoa){
        if (pessoa == null) {
            throw new IllegalArgumentException("Candidato não pode ser nulo.");
        }
        Set<String> habilidadesEmComum = new HashSet<>(requisitos);
        habilidadesEmComum.removeAll(pessoa.getHabilidades());
        return habilidadesEmComum.toString();
    }
}
