# CalculatorApp

Aplicação desktop de uma calculadora com operações aritméticas básicas, desenvolvida em JavaFX. A interface permite realizar soma, subtração, multiplicação, divisão, porcentagem e alteração de sinal, com resultados tratados por `BigDecimal`.

## Requisitos

- Java Development Kit (JDK) 21 ou superior
- Apache Maven 3.9 ou superior
- Sistema operacional compatível com JavaFX 21

O Maven baixa automaticamente as dependências do JavaFX e das bibliotecas de teste na primeira execução. Não há banco de dados, Docker ou variáveis de ambiente obrigatórias.

## Tecnologias

- Java 21
- JavaFX 21.0.2 (`javafx-controls` e `javafx-fxml`)
- Maven
- JUnit 5.10.2
- Mockito 5.11.0

## Estrutura do projeto

```text
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/calculator/
│   │   │   ├── App.java                         # Entrada da aplicação JavaFX
│   │   │   ├── controller/CalculatorController.java
│   │   │   ├── model/Calculation.java           # Representação de um cálculo
│   │   │   ├── model/Operator.java              # Operadores suportados
│   │   │   └── service/CalculatorService.java  # Regras e operações matemáticas
│   │   └── resources/
│   │       ├── css/style.css                    # Estilos da interface
│   │       └── fxml/calculator.fxml             # Layout da calculadora
│   └── test/java/com/calculator/                # Testes unitários
└── specs/                                       # Especificações do projeto
```

## Configuração e execução

### 1. Clonar o repositório

```bash
git clone <url-do-repositorio>
cd calculator
```

Substitua `<url-do-repositorio>` pela URL do repositório. Se o diretório criado tiver outro nome, entre nele antes de continuar.

### 2. Executar os testes

```bash
mvn clean test
```

Esse comando compila o projeto, executa os testes de `CalculatorService`, `Calculation` e `Operator`, e gera os relatórios em `target/surefire-reports/`.

### 3. Iniciar a aplicação

```bash
mvn javafx:run
```

A janela da calculadora será aberta. A aplicação não possui servidor HTTP nem uma URL local.

## Como usar

- Digite os números pelos botões da interface.
- Use `+`, `-`, `×` ou `÷` para selecionar uma operação.
- Pressione `=` para calcular.
- Use `.` para números decimais, `±` para alternar o sinal e `%` para dividir o valor atual por 100.
- Pressione `C` para limpar o estado da calculadora.

A divisão é arredondada para até 10 casas decimais, removendo zeros à direita. A tentativa de dividir por zero exibe a mensagem `Cannot divide by zero`.

## Comandos úteis

| Comando | Finalidade |
|---|---|
| `mvn clean test` | Limpa artefatos anteriores e executa os testes |
| `mvn test` | Executa os testes sem limpar o diretório `target/` |
| `mvn javafx:run` | Inicia a aplicação JavaFX |
| `mvn clean package` | Compila, testa e gera o artefato em `target/` |
| `mvn clean` | Remove os artefatos gerados pelo Maven |

## Build

Para validar o build completo:

```bash
mvn clean package
```

O resultado é gerado em `target/`. O projeto usa o `javafx-maven-plugin` com `com.calculator.App` como classe principal; o artefato padrão não é um pacote independente com todas as dependências JavaFX incorporadas. Para executar a aplicação durante o desenvolvimento, use `mvn javafx:run`.

## Contribuição

1. Crie uma branch para sua alteração:

   ```bash
   git switch -c feature/minha-alteracao
   ```

2. Implemente a mudança e adicione ou atualize os testes correspondentes.
3. Verifique o projeto localmente:

   ```bash
   mvn clean test
   ```

4. Faça um commit descritivo e abra um Pull Request para revisão.

Não há configuração de CI ou template de Pull Request versionado neste repositório. Se esses processos forem adotados, atualize esta seção e os comandos de validação.

## Manutenção deste README

Atualize este documento quando houver mudanças em:

- versão do Java, JavaFX, Maven ou bibliotecas de teste;
- comandos de execução, testes ou build;
- operações e comportamentos da calculadora;
- estrutura de diretórios e recursos da interface;
- processo de contribuição, CI ou distribuição.

## Licença

Nenhum arquivo de licença está presente no repositório no momento. Defina uma licença antes de distribuir o projeto e adicione o arquivo correspondente, normalmente `LICENSE` na raiz.
