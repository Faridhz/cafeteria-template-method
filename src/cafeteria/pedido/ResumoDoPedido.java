package cafeteria.pedido;

import cafeteria.io.Saida;

/**
 * Mostra os itens do pedido e o total.
 */
public class ResumoDoPedido {

    private final Pedido pedido;
    private final Saida saida;

    public ResumoDoPedido(Pedido pedido, Saida saida) {
        this.pedido = pedido;
        this.saida = saida;
    }

    public void mostrar() {
        saida.escreverLinha();

        if (pedido.estaVazio()) {
            saida.escreverLinha("Seu pedido está vazio.");
            return;
        }

        saida.escreverLinha("===== SEU PEDIDO =====");

        int numero = 1;
        for (Vendavel item : pedido.getItens()) {
            saida.escreverLinha(numero + ". " + item.getNome() + " - " + item.getPreco());
            numero++;
        }

        saida.escreverLinha("Total: " + pedido.getTotal());
    }
}

