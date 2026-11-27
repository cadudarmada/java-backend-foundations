package modulo03_excecoes.ex01_cadastro;

public class Main {
    public static void main(String[] args) {
        try {
            Usuario pessoa1 = new Usuario("Carlos", 27);
            System.out.println("Cadastro realizado com sucesso! Bem-vindo(a) " + pessoa1.getNome() + "!");
        }catch (IllegalArgumentException e){
            System.out.println("Falha ao cadastrar: " + e.getMessage());
        }

        try {
            Usuario pessoa2 = new Usuario("Carlos", 15);
        }catch (IllegalArgumentException e){
            System.out.println("Falha ao cadastrar: " + e.getMessage());
        }

        try {
            Usuario pessoa3 = new Usuario("     ", 27);
        }catch (IllegalArgumentException e){
            System.out.println("Falha ao cadastrar: " + e.getMessage());
        }
    }
}
