package modulo02_colecoes_listas.ex01_tarefas;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Tarefa> tarefas = new ArrayList<>();

        tarefas.add(new Tarefa("Escovar os dentes"));
        tarefas.add(new Tarefa("Remedio"));
        tarefas.add(new Tarefa("Estudar"));
        tarefas.add(new Tarefa("Ler"));

        tarefas.get(1).concluir();
        tarefas.remove(2);
        System.out.println(tarefas.size());

        for (Tarefa tarefa: tarefas){
            if (tarefa.isConcluida()){
                System.out.println("[X] " + tarefa.getTitulo());
            }else {
                System.out.println("[ ] " + tarefa.getTitulo());
            }
        }

    }
}
