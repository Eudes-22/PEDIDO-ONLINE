// EstadoEnviado.java
public class EstadoEnviado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("AVISO: Pedido já pago e enviado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("AVISO: O pedido já está em trânsito (Enviado).");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("OK: Entrega confirmada. Ciclo finalizado.");
        pedido.setEstado(new EstadoEntregue()); // Transição: Enviado -> Entregue
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("ERRO: Não é possível cancelar. O pedido já foi despachado.");
    }

    @Override
    public String getNomeEstado() {
        return "Enviado";
    }
}
