// EstadoCancelado.java
public class EstadoCancelado implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("ERRO: Pedido já cancelado. Não é possível pagar.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: Pedido já cancelado. Não é possível enviar.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: Pedido já cancelado. Não é possível entregar.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("AVISO: O pedido já está cancelado.");
    }

    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
}
