// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("--- DEMONSTRAÇÃO DO PADRÃO STATE ---");

        // 1. Fluxo de Sucesso
        System.out.println("\n=============================================");
        System.out.println("           FLUXO DE SUCESSO (PED-001)");
        System.out.println("=============================================");
        Pedido pedidoSucesso = new Pedido("PED-001");

        // Novo -> Tenta Enviar (Erro)
        pedidoSucesso.enviar();

        // Novo -> Pagar (Sucesso) -> Pago
        pedidoSucesso.pagar();

        // Pago -> Tenta Pagar (Aviso)
        pedidoSucesso.pagar();

        // Pago -> Enviar (Sucesso) -> Enviado
        pedidoSucesso.enviar();

        // Enviado -> Entregar (Sucesso) -> Entregue
        pedidoSucesso.entregar();

        // 2. Fluxo de Cancelamento
        System.out.println("\n=============================================");
        System.out.println("         FLUXO DE CANCELAMENTO (PED-002)");
        System.out.println("=============================================");
        Pedido pedidoCancelado = new Pedido("PED-002");

        // Novo -> Cancelar (Sucesso) -> Cancelado
        pedidoCancelado.cancelar();

        // Cancelado -> Tenta Pagar (Erro)
        pedidoCancelado.pagar();
    }
}
