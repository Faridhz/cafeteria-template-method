package cafeteria.app;

/**
 * Uma opção do menu principal: o texto exibido e a ação executada.
 */
public record OpcaoDeMenu(String rotulo, Runnable acao) {
}

