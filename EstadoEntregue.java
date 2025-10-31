// EstadoEntregue.java
public class EstadoEntregue implements EstadoPedido {

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("ERRO: Pedido finalizado e entregue.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: Pedido finalizado e entregue.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("AVISO: O pedido já foi entregue.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("ERRO: Não é possível cancelar após a entrega.");
    }

    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}
