// Pedido.java
public class Pedido {
    private EstadoPedido estadoAtual;
    private String idPedido;

    public Pedido(String idPedido) {
        this.idPedido = idPedido;
        // Estado inicial
        this.estadoAtual = new EstadoNovo();
        System.out.println("Pedido " + idPedido + " criado. Estado inicial: " + estadoAtual.getNomeEstado());
    }

    // Método para mudar o estado (usado pelas classes de estado para transição)
    public void setEstado(EstadoPedido novoEstado) {
        System.out.println("\n--- Transição de Estado do Pedido " + this.idPedido + " ---");
        System.out.println("Estado anterior: " + estadoAtual.getNomeEstado());
        this.estadoAtual = novoEstado;
        System.out.println("Novo estado: " + estadoAtual.getNomeEstado());
    }

    // Métodos de ação (delegam a chamada ao objeto de estado atual)
    public void pagar() {
        System.out.print("[" + estadoAtual.getNomeEstado() + "] Chamando pagar()... ");
        estadoAtual.pagar(this);
    }

    public void enviar() {
        System.out.print("[" + estadoAtual.getNomeEstado() + "] Chamando enviar()... ");
        estadoAtual.enviar(this);
    }

    public void entregar() {
        System.out.print("[" + estadoAtual.getNomeEstado() + "] Chamando entregar()... ");
        estadoAtual.entregar(this);
    }

    public void cancelar() {
        System.out.print("[" + estadoAtual.getNomeEstado() + "] Chamando cancelar()... ");
        estadoAtual.cancelar(this);
    }

    public String getStatus() {
        return estadoAtual.getNomeEstado();
    }
}

