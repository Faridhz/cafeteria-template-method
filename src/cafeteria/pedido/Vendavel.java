package cafeteria.pedido;

/**
 * Tudo o que o pedido precisa saber de um item: nome e preço.
 * O Pedido depende só deste contrato, não do preparo da bebida.
 */
public interface Vendavel {

    String getNome();

    Dinheiro getPreco();
}

