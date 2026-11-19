package cafeteria.cardapio;

import java.util.function.Supplier;
import cafeteria.bebidas.Bebida;

/**
 * Uma linha do cardápio: nome, pergunta de complementos (se houver) e a fábrica
 * que cria a bebida. Adicionar uma bebida ao menu é só registrar um novo item.
 */
public final class ItemCardapio {

    private final String nome;
    private final String perguntaComplementos; // null quando o cliente não escolhe
    private final FabricaDeBebida fabrica;

    private ItemCardapio(String nome, String perguntaComplementos, FabricaDeBebida fabrica) {
        this.nome = nome;
        this.perguntaComplementos = perguntaComplementos;
        this.fabrica = fabrica;
    }

    /** Bebida em que o cliente escolhe se quer os complementos. */
    public static ItemCardapio comComplementosOpcionais(String nome, String pergunta,
            FabricaDeBebida fabrica) {
        return new ItemCardapio(nome, pergunta, fabrica);
    }

    /** Bebida com receita fixa, sem pergunta ao cliente. */
    public static ItemCardapio semEscolhaDeComplementos(String nome, Supplier<Bebida> fabrica) {
        return new ItemCardapio(nome, null, comComplementos -> fabrica.get());
    }

    public boolean permiteEscolherComplementos() {
        return perguntaComplementos != null;
    }

    public String getPerguntaComplementos() {
        return perguntaComplementos;
    }

    public Bebida criar(boolean comComplementos) {
        return fabrica.criar(comComplementos);
    }

    /** Texto exibido no menu, com o preço calculado pela própria bebida. */
    public String descricaoComPreco() {
        if (!permiteEscolherComplementos()) {
            return nome + " (" + criar(true).getPreco() + ")";
        }
        return nome + " (" + criar(false).getPreco() + " sem complementos / "
                + criar(true).getPreco() + " com)";
    }
}

