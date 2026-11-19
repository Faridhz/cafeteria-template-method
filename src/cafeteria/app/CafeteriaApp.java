package cafeteria.app;

import java.util.List;
import java.util.Optional;
import cafeteria.io.Dialogo;
import cafeteria.io.Saida;

/**
 * Controla o menu principal: mostra as opções, lê a escolha e executa a ação.
 * Não conhece bebidas nem pedidos; recebe tudo pronto pelo construtor.
 */
public class CafeteriaApp {

    private final Saida saida;
    private final Dialogo dialogo;
    private final List<OpcaoDeMenu> opcoes;
    private final Runnable aoFinalizar;

    public CafeteriaApp(Saida saida, Dialogo dialogo, List<OpcaoDeMenu> opcoes,
            Runnable aoFinalizar) {
        this.saida = saida;
        this.dialogo = dialogo;
        this.opcoes = opcoes;
        this.aoFinalizar = aoFinalizar;
    }

    public void iniciar() {
        saida.escreverLinha("Bem-vindo à Cafeteria Artificial!");

        while (true) {
            mostrarMenu();

            Optional<String> escolha = dialogo.perguntar("Digite uma opção: ");

            if (escolha.isEmpty() || escolha.get().equals("0")) {
                break;
            }

            executar(escolha.get());
        }

        finalizarAtendimento();
    }

    private void mostrarMenu() {
        saida.escreverLinha();
        saida.escreverLinha("===== MENU DA CAFETERIA ARTIFICIAL =====");

        int numero = 1;
        for (OpcaoDeMenu opcao : opcoes) {
            saida.escreverLinha(numero + ". " + opcao.rotulo());
            numero++;
        }

        saida.escreverLinha("0. Finalizar atendimento");
    }

    private void executar(String escolha) {
        for (int i = 0; i < opcoes.size(); i++) {
            if (escolha.equals(String.valueOf(i + 1))) {
                opcoes.get(i).acao().run();
                return;
            }
        }

        saida.escreverLinha("Opção inválida. Escolha uma opção do menu.");
    }

    private void finalizarAtendimento() {
        aoFinalizar.run();
        saida.escreverLinha("Atendimento encerrado. Obrigado pela visita!");
    }
}

