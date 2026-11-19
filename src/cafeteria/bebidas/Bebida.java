package cafeteria.bebidas;

import cafeteria.io.Saida;
import cafeteria.pedido.Dinheiro;
import cafeteria.pedido.Vendavel;

/**
 * Classe base das bebidas (Template Method).
 *
 * preparar() define o roteiro comum de preparo e getPreco() define a regra
 * comum de preço. As subclasses só preenchem os passos que variam.
 */
public abstract class Bebida implements Vendavel {

    private final boolean comComplementos;

    protected Bebida(boolean comComplementos) {
        this.comComplementos = comComplementos;
    }

    // Template Method: as subclasses não alteram a ordem destes passos.
    public final void preparar(Saida saida) {
        RoteiroDePreparo roteiro = new RoteiroDePreparo(saida);

        saida.escreverLinha();
        saida.escreverLinha("Preparando " + getNome() + "...");

        aquecerBase(roteiro);
        adicionarIngredientePrincipal(roteiro);
        roteiro.passo("Despejando na xícara.");

        if (clienteQuerComplementos()) {
            adicionarComplementos(roteiro);
        } else {
            roteiro.passo("Sem complementos.");
        }

        roteiro.passo("Bebida servida.");
    }

    // Segundo template: o preço também segue uma regra única.
    @Override
    public final Dinheiro getPreco() {
        Dinheiro preco = getPrecoBase();
        return clienteQuerComplementos() ? preco.somar(getPrecoComplementos()) : preco;
    }

    // Passo com implementação padrão: a maioria das bebidas aquece água.
    protected void aquecerBase(RoteiroDePreparo roteiro) {
        roteiro.passo("Aquecendo a água.");
    }

    protected abstract void adicionarIngredientePrincipal(RoteiroDePreparo roteiro);

    protected abstract void adicionarComplementos(RoteiroDePreparo roteiro);

    // Hook: uma bebida pode decidir se usa os complementos.
    protected boolean clienteQuerComplementos() {
        return comComplementos;
    }

    protected abstract Dinheiro getPrecoBase();

    protected abstract Dinheiro getPrecoComplementos();

    @Override
    public abstract String getNome();
}

