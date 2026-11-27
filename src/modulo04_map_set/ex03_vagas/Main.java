package modulo04_map_set.ex03_vagas;

public class Main {
    public static void main(String[] args) {
        VagaEstagio tecnologia = new VagaEstagio("Backend");
        Candidato pessoa1 = new Candidato("Jose");
        Candidato pessoa2 = new Candidato("Maria");

        pessoa1.adicionarHabilidades("Java");
        pessoa1.adicionarHabilidades(" POO");
        pessoa1.adicionarHabilidades(" Jogar cartas");

        pessoa2.adicionarHabilidades("Java");
        pessoa2.adicionarHabilidades(" POO");
        pessoa2.adicionarHabilidades("SQL");

        tecnologia.adicionarRequisitos("Java");
        tecnologia.adicionarRequisitos("POO");
        tecnologia.adicionarRequisitos("SQL");
        tecnologia.adicionarRequisitos("GIT");

        System.out.println(tecnologia.conferirCandidato(pessoa1));
        System.out.println(tecnologia.conferirCandidato(pessoa2));

        System.out.println(tecnologia.faltaNoCandidato(pessoa1));
        System.out.println(tecnologia.faltaNoCandidato(pessoa2));
    }
}
