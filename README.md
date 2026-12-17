# Cafeteria tradição — Template Method e SOLID

Atividade da disciplina **Análise de Projetos II**.

Professor : José Raul de Brito Andrade

**Alunos:** Farid Hassan Zareh e Wallace Paiva Sobral

**Repositório:** https://github.com/Faridhz/cafeteria-template-method

Projeto acadêmico em Java que simula o atendimento de uma cafeteria pelo terminal. O preparo das bebidas usa o padrão **Template Method**, e o código segue os **5 princípios SOLID**.

## Minha contribuição

**Farid Hassan Zareh:** participei do desenvolvimento do código em Java e dos ajustes e melhorias no simulador. O projeto foi desenvolvido em dupla com Wallace Paiva Sobral.

## Demonstração no terminal

As capturas abaixo mostram trechos da mesma execução do programa: um café com açúcar e leite é adicionado por R$ 6,50, conferido no pedido e removido. Após a remoção, o total volta a R$ 0,00.

### 1. Fazer um pedido

![Terminal mostrando a seleção e o preparo de um café com complementos, com subtotal de R$ 6,50](docs/screenshots/01-pedido.png)

### 2. Consultar o total

![Terminal mostrando um café no pedido e o total de R$ 6,50](docs/screenshots/02-resumo.png)

### 3. Remover um item

![Terminal mostrando a remoção do café e o total atualizado de R$ 0,00](docs/screenshots/03-remocao.png)

---

## 1. Explicação do projeto

### O que o sistema faz

O cliente escolhe bebidas em um menu, decide se quer os complementos, informa a quantidade (1 a 20) e consulta o pedido com o total. Cada bebida é preparada passo a passo, e o programa mostra o que está sendo feito. Respostas inválidas são perguntadas novamente.

| Opção do menu | O que faz |
|---|---|
| 1. Fazer um pedido | Escolhe a bebida, os complementos e a quantidade e prepara cada unidade |
| 2. Ver pedido e total | Lista os itens e soma o total |
| 3. Demonstrar o preparo das bebidas | Prepara todas as bebidas, com e sem complementos, e mostra o total (R$ 29,00) |
| 4. Remover item do pedido | Lista os itens, permite cancelar ou remover uma unidade e atualiza o total |
| 0. Finalizar atendimento | Mostra o pedido final e encerra |

| Bebida | Sem complementos | Com complementos |
|---|---|---|
| Café (açúcar e leite) | R$ 5,00 | R$ 6,50 |
| Chá (limão e mel) | R$ 4,00 | R$ 5,50 |
| Chocolate quente (marshmallows incluídos) | R$ 8,00 | R$ 8,00 |

### Como executar

Requisitos: **JDK 17 ou superior** e **Maven 3.9+**. Abra o terminal na raiz do repositório clonado, onde estão `pom.xml` e `src/`. Os comandos funcionam no Windows, macOS e Linux.

```bash
mvn verify
java -jar target/cafeteria-tradicao-1.0.0.jar
```

O primeiro comando compila, executa os testes e gera o JAR. Para experimentar, escolha a opção **3** no menu para demonstrar o preparo das bebidas, ou **0** para sair. O aplicativo não usa dependências externas em execução; o JUnit é usado apenas nos testes. Para rodar só os testes: `mvn test`.

### Estrutura

```text
src/cafeteria/
├── app/       Menu, fluxo do pedido e demonstração
├── bebidas/   Template Method e receitas das bebidas
├── cardapio/  Bebidas disponíveis e fábricas
├── pedido/    Itens, valores e resumo do pedido
└── io/        Entrada, saída e implementação do console
```

### Como o Template Method foi aplicado

`Bebida.preparar()` é `final`: fixa a ordem do preparo, e as subclasses só preenchem os passos que variam.

```java
// Trecho ilustrativo; as reticências indicam etapas omitidas.
public final void preparar(Saida saida) {
    ...
    aquecerBase(roteiro);                      // 1. padrão (água); ChocolateQuente aquece leite
    adicionarIngredientePrincipal(roteiro);    // 2. abstrato
    roteiro.passo("Despejando na xícara.");    // 3. fixo

    if (clienteQuerComplementos()) {           // hook
        adicionarComplementos(roteiro);        // 4. abstrato
    } else {
        roteiro.passo("Sem complementos.");
    }

    roteiro.passo("Bebida servida.");          // 5. fixo
}
```

O hook `clienteQuerComplementos()` permite pular o passo 4. O preço segue a mesma ideia: `getPreco()` é `final` e soma `getPrecoBase()` com `getPrecoComplementos()` quando há complementos.

### Como os princípios SOLID foram aplicados

- **S — Responsabilidade única.** Cada classe tem um motivo para mudar: `Bebida` (receita e preço), `Pedido` (itens e total), `Dialogo` (validação das respostas), `Console` (entrada e saída), `CafeteriaApp` (menu) e `Main` (montagem).
- **O — Aberto/fechado.** Para vender uma nova bebida, basta criar uma subclasse de `Bebida` e registrá-la em `Main.criarCardapio()`. Menu, demonstração, pedido e resumo não mudam.
- **L — Substituição de Liskov.** `Cafe`, `Cha` e `ChocolateQuente` respeitam o contrato comum: podem ser preparadas e ter o preço consultado onde se espera uma `Bebida`, sem `instanceof`. Os métodos `final` ajudam a preservar a ordem do preparo e a regra comum de preço, mas não provam LSP por si só; as implementações das subclasses também precisam respeitar esse contrato.
- **I — Segregação de interfaces.** Contratos pequenos: `Pedido` conhece só `Vendavel` (nome e preço), e `Entrada` e `Saida` são separadas.
- **D — Inversão de dependência.** As classes não dependem de `Scanner` nem de `System.out`: `Dialogo` recebe `Entrada` e `Saida`; `Bebida`, `CafeteriaApp`, `FluxoDePedido`, `ResumoDoPedido` e `DemonstracaoTemplateMethod` escrevem por `Saida`; `ItemCardapio` cria bebidas por `FabricaDeBebida`. `Main` entrega tudo pronto pelos construtores.

---

## 2. Justificativa do padrão escolhido

### Por que o Template Method é o mais adequado

- **O roteiro é o mesmo para toda bebida** (esquentar, colocar o ingrediente, despejar, complementar, servir). Muda o conteúdo de alguns passos, não a ordem.
- **Elimina duplicação.** A sequência existe uma única vez, em `Bebida.preparar()`, em vez de ser repetida em cada bebida.
- **Garante o padrão da receita.** Como `preparar()` é `final`, nenhuma bebida pula uma etapa ou troca a ordem.
- **O hook cobre o passo opcional** (com ou sem complementos) sem criar uma classe para cada variação.
- **É simples** para um sistema com poucas bebidas e fácil de explicar.

Limite: depende de herança e de uma sequência fixa. Se os complementos pudessem ser combinados livremente, o número de subclasses cresceria.

### Outros padrões que também poderiam ser usados

| Padrão | Como ajudaria | Por que não é o principal |
|---|---|---|
| **Strategy** | Trocar o método de preparo ou as regras de preço em tempo de execução | O roteiro aqui é sempre o mesmo; Strategy substitui o algoritmo inteiro e repetiria a sequência |
| **Decorator** | Empilhar complementos (café + leite + canela), somando o preço de cada um | Melhor opção se os complementos virarem combináveis; hoje o hook resolve |
| **Factory Method** | Centralizar a criação das bebidas | Resolve a criação, não o roteiro; já aparece no projeto (`FabricaDeBebida`) |
| **Builder** | Montar bebidas personalizadas por etapas | O sistema não tem pedidos customizados |

**Conclusão:** para poucas bebidas com o mesmo roteiro e variação em alguns passos, o Template Method é a escolha mais direta. Se o sistema crescer, a evolução natural é manter o Template Method para a receita, usar Decorator para complementos combináveis e Strategy para preços e promoções.
