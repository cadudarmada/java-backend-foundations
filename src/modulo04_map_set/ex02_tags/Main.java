package modulo04_map_set.ex02_tags;

public class Main {
    public static void main(String[] args) {
        BlogPost culinaria = new BlogPost("Almoço de Domingo");
        culinaria.adicionarTag("Delicia");
        culinaria.adicionarTag("FIT");
        culinaria.adicionarTag(" ConfortFood");
        culinaria.adicionarTag(" FIT ");
        culinaria.adicionarTag("DELICIA");

        culinaria.exibirPost();
    }
}
