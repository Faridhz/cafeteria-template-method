package cafeteria.io;

import java.util.Optional;

/**
 * Origem das respostas do cliente.
 */
public interface Entrada {

    /** Próxima linha digitada, ou vazio quando não há mais entrada. */
    Optional<String> lerLinha();
}

