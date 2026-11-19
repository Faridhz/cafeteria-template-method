package cafeteria.pedido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Guarda os itens pedidos pelo cliente e calcula o total.
 * Conhece apenas o contrato Vendavel, nunca uma bebida específica.
 */
public class Pedido {

    private final List<Vendavel> itens = new ArrayList<>();

    public void adicionar(Vendavel item) {
        itens.add(item);
    }

    /** Remove do pedido a unidade indicada. */
    public boolean remover(Vendavel item) {
        return itens.remove(item);
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public List<Vendavel> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public Dinheiro getTotal() {
        Dinheiro total = Dinheiro.ZERO;
        for (Vendavel item : itens) {
            total = total.somar(item.getPreco());
        }
        return total;
    }
}

