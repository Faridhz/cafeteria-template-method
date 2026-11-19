package cafeteria.bebidas;

import cafeteria.pedido.Dinheiro;

/**
 * Chocolate quente usa leite como base e sempre leva marshmallows.
 */
public class ChocolateQuente extends Bebida {

    private static final Dinheiro PRECO_BASE = Dinheiro.de("8.00");

    public ChocolateQuente() {
        super(true);
    }

    @Override
    protected void aquecerBase(RoteiroDePreparo roteiro) {
        roteiro.passo("Aquecendo o leite.");
    }

    @Override
    protected void adicionarIngredientePrincipal(RoteiroDePreparo roteiro) {
        roteiro.passo("Misturando o chocolate em pó no leite.");
    }

    @Override
    protected void adicionarComplementos(RoteiroDePreparo roteiro) {
        roteiro.passo("Adicionando marshmallows.");
    }

    @Override
    protected Dinheiro getPrecoBase() {
        return PRECO_BASE;
    }

    // Os marshmallows já estão incluídos no preço base.
    @Override
    protected Dinheiro getPrecoComplementos() {
        return Dinheiro.ZERO;
    }

    @Override
    public String getNome() {
        return "chocolate quente";
    }
}

