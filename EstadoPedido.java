// EstadoPedido.java
public interface EstadoPedido {
    /**
     * Tenta registrar o pagamento do pedido.
     */
    void pagar(Pedido pedido);

    /**
     * Tenta despachar o pedido.
     */
    void enviar(Pedido pedido);

    /**
     * Tenta confirmar a entrega do pedido.
     */
    void entregar(Pedido pedido);

    /**
     * Tenta cancelar o pedido.
     */
    void cancelar(Pedido pedido);

    /**
     * Retorna o nome do estado atual.
     */
    String getNomeEstado();
}