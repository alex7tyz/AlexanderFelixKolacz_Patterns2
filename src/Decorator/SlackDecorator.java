package Decorator;

public class SlackDecorator extends NotifierDecorator {
    public SlackDecorator(Notifier wrappee) {
        super(wrappee);
    }
    public void send(String message) {
        wrappee.send(message);
        System.out.println("Enviando SLACK: " + message);
    }
}