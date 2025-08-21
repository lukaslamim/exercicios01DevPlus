package InterfaceDeNotificacoes;

public class SMS implements Notificacao {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviado mensagem por sms: "  + mensagem);
    }
}
