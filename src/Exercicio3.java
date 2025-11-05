import java.util.ArrayList;

interface Notificacao {
    void enviar(String mensagem);
}

class EmailNotificacao implements Notificacao {
    String enderecoEmail;
    EmailNotificacao(String enderecoEmail) { this.enderecoEmail = enderecoEmail; }
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail para " + enderecoEmail + ": " + mensagem);
    }
}

class SMSNotificacao implements Notificacao {
    String numeroTelefone;
    SMSNotificacao(String numeroTelefone) { this.numeroTelefone = numeroTelefone; }
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS para " + numeroTelefone + ": " + mensagem);
    }
}

class PushNotificacao implements Notificacao {
    String tokenDispositivo;
    PushNotificacao(String tokenDispositivo) { this.tokenDispositivo = tokenDispositivo; }
    public void enviar(String mensagem) {
        System.out.println("Enviando notificação push para o dispositivo " + tokenDispositivo + ": " + mensagem);
    }
}

public class Exercicio3 {
    public static void main(String[] args) {
        ArrayList<Notificacao> notificacoes = new ArrayList<>();
        notificacoes.add(new EmailNotificacao("[usuario@email.com](mailto:usuario@email.com)"));
        notificacoes.add(new SMSNotificacao("+5591987654321"));
        notificacoes.add(new PushNotificacao("token123ABC"));
        for (Notificacao n : notificacoes) {
            n.enviar("Sua compra foi aprovada!");
        }
    }
}
