package br.csi.energy_2_go.handler;

public abstract class BaseHandler {

    protected BaseHandler next;


    public BaseHandler setNext(BaseHandler next) {
        this.next = next;
        return next;
    }


    public void handle(String message) {
        if (canHandle(message)) {
            process(message);
        } else if (next != null) {
            next.handle(message);
        } else {
            System.out.println("[BaseHandler] Nenhum handler processou a mensagem: " + message);
        }
    }


    protected abstract boolean canHandle(String message);


    protected abstract void process(String message);
}