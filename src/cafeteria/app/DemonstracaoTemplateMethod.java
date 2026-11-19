package cafeteria.app;

import java.util.ArrayList;
import java.util.List;
import cafeteria.bebidas.Bebida;
import cafeteria.cardapio.Cardapio;
import cafeteria.cardapio.ItemCardapio;
import cafeteria.io.Saida;
import cafeteria.pedido.Dinheiro;

/**
 * Conteúdo didático: mostra o preparo de todas as bebidas do cardápio
 * e explica o padrão. Novas bebidas do cardápio aparecem aqui sozinhas.
 */
public class DemonstracaoTemplateMethod {

    private final Cardapio cardapio;
    private final Saida saida;

    public DemonstracaoTemplateMethod(Cardapio cardapio, Saida saida) {
        this.cardapio = cardapio;
        this.saida = saida;
    }

    public void demonstrar() {
        Dinheiro total = Dinheiro.ZERO;

        saida.escreverLinha();
        saida.escreverLinha("=== DEMONSTRAÇÃO DO TEMPLATE METHOD ===");

        for (Bebida bebida : bebidasDaDemonstracao()) {
            bebida.preparar(saida);
            saida.escreverLinha("Preço: " + bebida.getPreco());
            total = total.somar(bebida.getPreco());
        }

        saida.escreverLinha("Total da demonstração: " + total);
    }

    public void explicar() {
        saida.escreverLinha();
        saida.escreverLinha("Bebida.preparar() define a ordem do preparo e é final.");
        saida.escreverLinha("As subclasses implementam os passos que mudam.");
        saida.escreverLinha("clienteQuerComplementos() é um hook que pode pular");
        saida.escreverLinha("os complementos quando o cliente não os quer.");
    }

    // Cada item do cardápio é preparado com complementos e, se houver escolha, sem eles.
    private List<Bebida> bebidasDaDemonstracao() {
        List<Bebida> bebidas = new ArrayList<>();

        for (ItemCardapio item : cardapio.getItens()) {
            bebidas.add(item.criar(true));
            if (item.permiteEscolherComplementos()) {
                bebidas.add(item.criar(false));
            }
        }

        return bebidas;
    }
}

