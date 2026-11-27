package modulo02_colecoes_listas.ex02_notificacoes;

public class EmailNotificador implements Notificador{


    @Override
    public void enviarMensagem(String destinatario, String mensagem) {
        System.out.println(destinatario + ": " + mensagem + " via email.");
    }
}
