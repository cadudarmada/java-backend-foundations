package modulo02_colecoes_listas.ex02_notificacoes;

import java.util.ArrayList;
import java.util.List;

public class MainNotificador {

    private List<Notificador> canaisAtivos = new ArrayList<>();

    public void adicionarCanal(Notificador canal) {
        if (canal != null) {
            this.canaisAtivos.add(canal);
        }
    }

    public void dispararAlerta(String usuario, String mensagem){
        for(Notificador n: this.canaisAtivos){
            n.enviarMensagem(usuario,mensagem);
        }
    }
}

