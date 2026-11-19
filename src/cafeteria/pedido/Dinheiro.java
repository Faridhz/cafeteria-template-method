package cafeteria.pedido;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Objects;

/**
 * Valor monetário imutável em reais.
 * Substitui o uso de double para preços, que acumula erros de arredondamento.
 */
public record Dinheiro(BigDecimal valor) {

    public static final Dinheiro ZERO = Dinheiro.de("0.00");

    private static final Locale LOCAL_BRASIL = Locale.forLanguageTag("pt-BR");

    public Dinheiro {
        Objects.requireNonNull(valor, "valor");
        valor = valor.setScale(2, RoundingMode.HALF_UP);
    }

    public static Dinheiro de(String valor) {
        return new Dinheiro(new BigDecimal(valor));
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(valor.add(outro.valor));
    }

    public Dinheiro multiplicar(int quantidade) {
        return new Dinheiro(valor.multiply(BigDecimal.valueOf(quantidade)));
    }

    @Override
    public String toString() {
        return String.format(LOCAL_BRASIL, "R$ %.2f", valor);
    }
}

