// EstadoPago.java
public class EstadoPago implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("AVISO: O pagamento já foi processado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("OK: Despachando pedido para envio.");
        pedido.setEstado(new EstadoEnviado()); // Transição: Pago -> Enviado
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: O pedido deve ser ENVIADO antes da entrega.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("OK: Pedido cancelado. Reembolso em processamento.");
        pedido.setEstado(new EstadoCancelado()); // Transição: Pago -> Cancelado
    }

    @Override
    public String getNomeEstado() {
        return "Pago";
    }
}