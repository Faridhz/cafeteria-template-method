package cafeteria.cardapio;

import cafeteria.bebidas.Bebida;

/**
 * Sabe criar uma bebida, com ou sem complementos.
 */
@FunctionalInterface
public interface FabricaDeBebida {

    Bebida criar(boolean comComplementos);
}

