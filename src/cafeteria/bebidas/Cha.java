package cafeteria.bebidas;

import cafeteria.pedido.Dinheiro;

/**
 * Chá preparado com ou sem limão e mel.
 */
public class Cha extends Bebida {

    private static final Dinheiro PRECO_BASE = Dinheiro.de("4.00");
    private static final Dinheiro PRECO_COMPLEMENTOS = Dinheiro.de("1.50");

    public Cha(boolean comComplementos) {
        super(comComplementos);
    }

    @Override
    protected void adicionarIngredientePrincipal(RoteiroDePreparo roteiro) {
        roteiro.passo("Colocando o saquinho de chá na água quente.");
    }

    @Override
    protected void adicionarComplementos(RoteiroDePreparo roteiro) {
        roteiro.passo("Adicionando limão e mel.");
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
        return "chá";
    }
}

