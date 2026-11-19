package cafeteria.bebidas;

import cafeteria.pedido.Dinheiro;

/**
 * Café preparado com ou sem açúcar e leite.
 */
public class Cafe extends Bebida {

    private static final Dinheiro PRECO_BASE = Dinheiro.de("5.00");
    private static final Dinheiro PRECO_COMPLEMENTOS = Dinheiro.de("1.50");

    public Cafe(boolean comComplementos) {
        super(comComplementos);
    }

    @Override
    protected void adicionarIngredientePrincipal(RoteiroDePreparo roteiro) {
        roteiro.passo("Coando o café na água quente.");
    }

    @Override
    protected void adicionarComplementos(RoteiroDePreparo roteiro) {
        roteiro.passo("Adicionando açúcar e leite.");
    }

    @Override
    protected Dinheiro getPrecoBase() {
        return PRECO_BASE;
    }

    @Override
    protected Dinheiro getPrecoComplementos() {
        return PRECO_COMPLEMENTOS;
    }

    @Override
    public String getNome() {
        return "café";
    }
}

