package cafeteria.app;

import java.util.Optional;
import cafeteria.bebidas.Bebida;
import cafeteria.cardapio.Cardapio;
import cafeteria.cardapio.ItemCardapio;
import cafeteria.io.Dialogo;
import cafeteria.io.Saida;
import cafeteria.pedido.Pedido;

/**
 * Fluxo de "Fazer um pedido": escolher a bebida, a quantidade,
 * preparar cada unidade e adicioná-la ao pedido.
 */
public class FluxoDePedido {

    private static final int QUANTIDADE_MAXIMA = 20;

    private final Cardapio cardapio;
    private final Pedido pedido;
    private final Dialogo dialogo;
    private final Saida saida;

    public FluxoDePedido(Cardapio cardapio, Pedido pedido, Dialogo dialogo, Saida saida) {
        this.cardapio = cardapio;
        this.pedido = pedido;
        this.dialogo = dialogo;
        this.saida = saida;
    }

    public void executar() {
        Optional<Bebida> escolhida = escolherBebida();

        if (escolhida.isEmpty()) {
            return;
        }

        Bebida bebida = escolhida.get();
        int quantidade = dialogo.lerQuantidade(QUANTIDADE_MAXIMA);

        if (quantidade == 0) {
            saida.escreverLinha("Pedido cancelado.");
            return;
        }

        saida.escreverLinha();
        for (int i = 0; i < quantidade; i++) {
            bebida.preparar(saida);
            pedido.adicionar(bebida);
        }

        saida.escreverLinha(quantidade + " unidade(s) de " + bebida.getNome()
                + " adicionada(s).");
        saida.escreverLinha("Subtotal do item: " + bebida.getPreco().multiplicar(quantidade));
    }

    private Optional<Bebida> escolherBebida() {
        while (true) {
            mostrarCardapio();

            Optional<String> opcao = dialogo.perguntar("Digite uma opção: ");

            if (opcao.isEmpty() || opcao.get().equals("0")) {
                return Optional.empty();
            }

            Optional<ItemCardapio> item = cardapio.buscarPorNumero(opcao.get());

            if (item.isPresent()) {
                return Optional.of(criarBebida(item.get()));
            }

            saida.escreverLinha("Opção inválida. Escolha " + cardapio.numerosDasOpcoes()
                    + " ou 0.");
        }
    }

    private void mostrarCardapio() {
        saida.escreverLinha();
        saida.escreverLinha("Escolha uma bebida:");

        int numero = 1;
        for (ItemCardapio item : cardapio.getItens()) {
            saida.escreverLinha(numero + ". " + item.descricaoComPreco());
            numero++;
        }

        saida.escreverLinha("0. Voltar ao menu");
    }

    private Bebida criarBebida(ItemCardapio item) {
        boolean comComplementos = item.permiteEscolherComplementos()
                && dialogo.perguntarSimNao(item.getPerguntaComplementos());
        return item.criar(comComplementos);
    }
}

