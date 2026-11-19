package cafeteria.bebidas;

import cafeteria.io.Saida;

/**
 * Registra os passos do preparo e cuida da numeração.
 * Quem numera é o Template Method, então as subclasses só descrevem o que fazem.
 */
public final class RoteiroDePreparo {

    private final Saida saida;
    private int numeroDoPasso = 0;

    RoteiroDePreparo(Saida saida) {
        this.saida = saida;
    }

    public void passo(String descricao) {
        numeroDoPasso++;
        saida.escreverLinha(numeroDoPasso + ". " + descricao);
    }
}

