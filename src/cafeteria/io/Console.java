package cafeteria.io;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;
import java.util.Optional;
import java.util.Scanner;

/**
 * Implementação de Entrada e Saida usando o teclado e o terminal.
 * É o único lugar do projeto que conhece Scanner e System.out.
 */
public class Console implements Entrada, Saida, AutoCloseable {

    private final Charset charset = detectarCharsetDoTerminal();
    private final Scanner leitor = new Scanner(System.in, charset);
    private final PrintStream escritor = new PrintStream(System.out, true, charset);

    private static Charset detectarCharsetDoTerminal() {
        if (isWindows()) {
            try {
                Process processo = new ProcessBuilder("cmd.exe", "/d", "/c", "chcp")
                        .redirectErrorStream(true)
                        .start();
                String saida = new String(processo.getInputStream().readAllBytes(),
                        StandardCharsets.US_ASCII);
                processo.waitFor();

                java.util.regex.Matcher codigo =
                        java.util.regex.Pattern.compile("(\\d+)").matcher(saida);
                if (codigo.find()) {
                    int pagina = Integer.parseInt(codigo.group(1));
                    if (pagina == 65001) {
                        return StandardCharsets.UTF_8;
                    }
                    return Charset.forName("Cp" + pagina);
                }
            } catch (Exception ignorada) {
                // Usa o charset UTF-8 abaixo quando a página não puder ser consultada.
            }
        }
        return StandardCharsets.UTF_8;
    }

    private static boolean isWindows() {
        return System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT)
                .startsWith("windows");
    }

    @Override
    public Optional<String> lerLinha() {
        return leitor.hasNextLine() ? Optional.of(leitor.nextLine()) : Optional.empty();
    }

    @Override
    public void escreverLinha(String texto) {
        escritor.println(texto);
    }

    @Override
    public void escreverLinha() {
        escritor.println();
    }

    @Override
    public void escrever(String texto) {
        escritor.print(texto);
    }

    @Override
    public void close() {
        leitor.close();
    }
}

