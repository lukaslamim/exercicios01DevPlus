package InterfaceDeNotificacoes;

import java.util.ArrayList;
import java.util.List;

public class BootNotificacao {

    List<Notificacao> notificacaos = new ArrayList<>();

    public void makeNotificacao() {
        Email email = new Email();
        notificacaos.add(email);

        SMS sms = new SMS();
        notificacaos.add(sms);

    }

    public void dispararNotificacao() {
        for  (Notificacao notificacao : notificacaos) {
            notificacao.enviarMensagem("Alouu");
        }
    }

}
