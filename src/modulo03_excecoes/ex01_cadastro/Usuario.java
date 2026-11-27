package modulo03_excecoes.ex01_cadastro;

public class Usuario {
    private String nome;
    private int idade;

    public Usuario(String nome, int idade){
        if (nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (idade < 18){
            throw new IllegalArgumentException("Usuário deve ser maior de idade (18+).");
        }
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}
