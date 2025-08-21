package InterfaceDeNotificacoes;

public class Email implements Notificacao{
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviado mensagem por email: "  + mensagem);
    }
}
