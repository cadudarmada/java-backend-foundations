package modulo02_colecoes_listas.ex01_tarefas;

public class Tarefa {
    private String titulo;
    private boolean concluida;

    public Tarefa(String titulo) {
        this.titulo = titulo;
        concluida = false;
    }

    public void concluir(){
        this.concluida = true;
    }

    public String getTitulo(){
        return titulo;
    }

    public boolean isConcluida(){
        return concluida;
    }
}
