package cafeteria.pedido;

import cafeteria.bebidas.Cafe;
import cafeteria.bebidas.Cha;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {
    @Test
    void cobraPrecoBaseSemComplementos() {
        assertEquals(Dinheiro.de("5.00"), new Cafe(false).getPreco());
    }

    @Test
    void somaAdicionalAoPrecoBaseComComplementos() {
        assertEquals(Dinheiro.de("6.50"), new Cafe(true).getPreco());
    }

    @Test
    void somaPrecosDosItens() {
        Pedido pedido = new Pedido();
        pedido.adicionar(new Cafe(true));
        pedido.adicionar(new Cha(false));

        assertEquals(Dinheiro.de("10.50"), pedido.getTotal());
    }

    @Test
    void recalculaTotalAposRemoverUmaUnidade() {
        Pedido pedido = new Pedido();
        Cafe primeiro = new Cafe(true);
        Cafe segundo = new Cafe(true);
        pedido.adicionar(primeiro);
        pedido.adicionar(segundo);

        assertTrue(pedido.remover(primeiro));
        assertEquals(1, pedido.getItens().size());
        assertEquals(Dinheiro.de("6.50"), pedido.getTotal());
        assertTrue(pedido.remover(segundo));
        assertTrue(pedido.estaVazio());
        assertEquals(Dinheiro.ZERO, pedido.getTotal());
    }
}
