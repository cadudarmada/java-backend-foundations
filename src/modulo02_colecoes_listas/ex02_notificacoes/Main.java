package modulo02_colecoes_listas.ex02_notificacoes;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

       MainNotificador gerenciador = new MainNotificador();

       gerenciador.adicionarCanal(new EmailNotificador());
       gerenciador.adicionarCanal(new PushNotificador());
       gerenciador.adicionarCanal(new SmsNotificador());

       gerenciador.dispararAlerta("carlos","bom dia!");



    }
}
