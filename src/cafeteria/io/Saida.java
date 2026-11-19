package cafeteria.io;

/**
 * Destino das mensagens do sistema (console, arquivo, tela...).
 */
public interface Saida {

    /** Escreve o texto e quebra a linha. */
    void escreverLinha(String texto);

    /** Escreve apenas uma quebra de linha. */
    void escreverLinha();

    /** Escreve o texto sem quebrar a linha (usado em perguntas). */
    void escrever(String texto);
}

