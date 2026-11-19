package cafeteria.app;

import java.util.List;
import cafeteria.bebidas.Cafe;
import cafeteria.bebidas.Cha;
import cafeteria.bebidas.ChocolateQuente;
import cafeteria.cardapio.Cardapio;
import cafeteria.cardapio.ItemCardapio;
import cafeteria.io.Console;
import cafeteria.io.Dialogo;
import cafeteria.pedido.Pedido;
import cafeteria.pedido.ResumoDoPedido;

/**
 * Ponto de entrada do projeto. Use Run ou Debug nesta classe.
 * É aqui que as peças são montadas (injeção de dependências).
 */
public class Main {

    public static void main(String[] args) {
        try (Console console = new Console()) {
            Cardapio cardapio = criarCardapio();
            Pedido pedido = new Pedido();
            Dialogo dialogo = new Dialogo(console, console);

            FluxoDePedido fluxoDePedido = new FluxoDePedido(cardapio, pedido, dialogo, console);
            ResumoDoPedido resumo = new ResumoDoPedido(pedido, console);
            RemocaoDePedido remocao = new RemocaoDePedido(pedido, dialogo, console);
            DemonstracaoTemplateMethod demonstracao =
                    new DemonstracaoTemplateMethod(cardapio, console);

            List<OpcaoDeMenu> opcoes = List.of(
                    new OpcaoDeMenu("Fazer um pedido", fluxoDePedido::executar),
                    new OpcaoDeMenu("Ver pedido e total", resumo::mostrar),
                    new OpcaoDeMenu("Demonstrar o preparo das bebidas", demonstracao::demonstrar),
                    new OpcaoDeMenu("Remover item do pedido", remocao::executar));

            new CafeteriaApp(console, dialogo, opcoes, resumo::mostrar).iniciar();
        }
    }

    // Para vender uma nova bebida: criar a subclasse de Bebida e registrar aqui.
    private static Cardapio criarCardapio() {
        return new Cardapio()
                .adicionar(ItemCardapio.comComplementosOpcionais(
                        "Café", "Deseja açúcar e leite?", Cafe::new))
                .adicionar(ItemCardapio.comComplementosOpcionais(
                        "Chá", "Deseja limão e mel?", Cha::new))
                .adicionar(ItemCardapio.semEscolhaDeComplementos(
                        "Chocolate quente", ChocolateQuente::new));
    }
}

