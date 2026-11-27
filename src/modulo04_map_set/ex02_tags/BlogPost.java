package modulo04_map_set.ex02_tags;

import java.util.HashSet;
import java.util.Set;

public class BlogPost {
    private String titulo;
    private Set<String> tags = new HashSet<>();

    public String getTitulo() {
        return titulo;
    }

    public BlogPost(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()){
            throw new IllegalArgumentException("O titulo não pode ser nulo ou vazio.");
        }
        this.titulo = titulo;
    }

    public void adicionarTag(String tag){
        if (tag == null || tag.trim().isEmpty()){
            throw new IllegalArgumentException("A tag adicionada não pode ser nula ou vazia.");
        }
        tags.add(tag.trim().toLowerCase());
    }

    public void exibirPost(){
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Quantidade de tags usadas: " + tags.size());
        System.out.println("Tags usadas: ");
        for (String tag: tags){
            System.out.println(tag);
        }
    }
}
