package app;


public class NotificadorPedidos {
    public static void notifySaiuParaEntrega(Pedido p) {
        System.out.println("[NOTIFICAÇÃO] Pedido #" + p.getNumero() + " saiu para entrega.");
    }
}
