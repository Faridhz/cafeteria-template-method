package cafeteria.app;

import java.util.List;
import java.util.Optional;
import cafeteria.io.Dialogo;
import cafeteria.io.Saida;
import cafeteria.pedido.Pedido;
import cafeteria.pedido.Vendavel;

/**
 * Permite remover uma unidade escolhida pelo cliente do pedido atual.
 */
public class RemocaoDePedido {

    private final Pedido pedido;
    private final Dialogo dialogo;
    private final Saida saida;

    public RemocaoDePedido(Pedido pedido, Dialogo dialogo, Saida saida) {
        this.pedido = pedido;
        this.dialogo = dialogo;
        this.saida = saida;
    }

    public void executar() {
        if (pedido.estaVazio()) {
            saida.escreverLinha("Não há itens no pedido para remover.");
            return;
        }

        while (true) {
            List<Vendavel> itens = pedido.getItens();
            saida.escreverLinha();
            saida.escreverLinha("Escolha o item que deseja remover:");

            for (int i = 0; i < itens.size(); i++) {
                Vendavel item = itens.get(i);
                saida.escreverLinha((i + 1) + ". " + item.getNome() + " - " + item.getPreco());
            }
            saida.escreverLinha("0. Voltar ao menu");

            Optional<String> resposta = dialogo.perguntar("Digite o número do item: ");
            if (resposta.isEmpty() || resposta.get().equals("0")) {
                saida.escreverLinha("Remoção cancelada.");
                return;
            }

            try {
                int numero = Integer.parseInt(resposta.get());
                if (numero >= 1 && numero <= itens.size()) {
                    Vendavel removido = itens.get(numero - 1);
                    if (pedido.remover(removido)) {
                        saida.escreverLinha("Item removido: " + removido.getNome() + ".");
                        saida.escreverLinha("Total atualizado: " + pedido.getTotal());
                    }
                    return;
                }
            } catch (NumberFormatException e) {
                // A mensagem abaixo pede uma opção numérica válida.
            }

            saida.escreverLinha("Opção inválida. Escolha um número da lista ou 0 para voltar.");
        }
    }
}