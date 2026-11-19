package cafeteria.io;

import java.util.Locale;
import java.util.Optional;

/**
 * Conversa com o cliente: faz perguntas, valida as respostas e repete
 * a pergunta quando a resposta é inválida.
 * Quando a entrada termina, devolve um valor seguro (vazio, não ou 0).
 */
public class Dialogo {

    private final Entrada entrada;
    private final Saida saida;

    public Dialogo(Entrada entrada, Saida saida) {
        this.entrada = entrada;
        this.saida = saida;
    }

    /** Mostra o texto e devolve a resposta sem espaços nas pontas. */
    public Optional<String> perguntar(String texto) {
        saida.escrever(texto);
        return entrada.lerLinha().map(String::trim);
    }

    public boolean perguntarSimNao(String pergunta) {
        while (true) {
            Optional<String> resposta = perguntar(pergunta + " (s/n): ");

            if (resposta.isEmpty()) {
                return false;
            }

            String texto = resposta.get().toLowerCase(Locale.ROOT);

            if (texto.equals("s") || texto.equals("sim")) {
                return true;
            }

            if (texto.equals("n") || texto.equals("nao") || texto.equals("não")) {
                return false;
            }

            saida.escreverLinha("Resposta inválida. Digite s para sim ou n para não.");
        }
    }

    /** Lê uma quantidade de 1 a maximo, ou 0 para cancelar. */
    public int lerQuantidade(int maximo) {
        while (true) {
            Optional<String> resposta = perguntar("Quantas unidades? (1 a " + maximo
                    + ", ou 0 para cancelar): ");

            if (resposta.isEmpty()) {
                return 0;
            }

            try {
                int quantidade = Integer.parseInt(resposta.get());
                if (quantidade == 0) {
                    return 0;
                }
                if (quantidade >= 1 && quantidade <= maximo) {
                    return quantidade;
                }
            } catch (NumberFormatException e) {
                // A mensagem abaixo orienta o cliente a digitar um número válido.
            }

            saida.escreverLinha("Quantidade inválida. Digite um número de 1 a "
                    + maximo + " ou 0 para cancelar.");
        }
    }
}

