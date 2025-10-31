// EstadoNovo.java
public class EstadoNovo implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("OK: Pagamento confirmado.");
        pedido.setEstado(new EstadoPago()); // Transição: Novo -> Pago
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: O pedido deve ser PAGO antes de ser enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: O pedido não está pronto para entrega.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("OK: Pedido cancelado antes do pagamento.");
        pedido.setEstado(new EstadoCancelado()); // Transição: Novo -> Cancelado
    }

    @Override
    public String getNomeEstado() {
        return "Novo";
    }
}
