package cafeteria.cardapio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Lista de bebidas oferecidas pela cafeteria.
 * As opções do menu (1, 2, 3...) são numeradas a partir da ordem de cadastro.
 */
public class Cardapio {

    private final List<ItemCardapio> itens = new ArrayList<>();

    public Cardapio adicionar(ItemCardapio item) {
        itens.add(item);
        return this;
    }

    public List<ItemCardapio> getItens() {
        return Collections.unmodifiableList(itens);
    }

    /** Procura pelo número digitado pelo cliente (1 para o primeiro item). */
    public Optional<ItemCardapio> buscarPorNumero(String numero) {
        for (int i = 0; i < itens.size(); i++) {
            if (numero.equals(String.valueOf(i + 1))) {
                return Optional.of(itens.get(i));
            }
        }
        return Optional.empty();
    }

    /** Números válidos para mensagens de erro, como "1, 2, 3". */
    public String numerosDasOpcoes() {
        List<String> numeros = new ArrayList<>();
        for (int i = 1; i <= itens.size(); i++) {
            numeros.add(String.valueOf(i));
        }
        return String.join(", ", numeros);
    }
}

