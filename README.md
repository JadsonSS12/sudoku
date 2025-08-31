
# Sudoku Swing UI

Frontend em Java Swing para um back-end de Sudoku (pacotes `br.com.dio.*`). Este projeto **não** depende do back-end em tempo de compilação: ele usa *reflexão* para integrar com as classes `br.com.dio.model.Board` e `br.com.dio.model.Space`, caso estejam presentes no classpath.

Se o back-end **não** estiver no classpath, a UI ainda funciona usando um tabuleiro embutido (gabarito/esperado) e validação local.

## Como executar

### Via Maven (recomendado)
```bash
mvn clean package
java -jar target/sudoku-swing-ui-1.0.0-jar-with-dependencies.jar
```

### Via IDE
Abra o projeto e rode a classe `com.example.sudoku.ui.SudokuApp`.

## Integração com o seu back-end

Se você quiser que a UI use suas classes reais, basta adicionar o seu projeto/jar ao classpath na IDE ou executar:

```bash
java -cp "target/sudoku-swing-ui-1.0.0-jar-with-dependencies.jar:/caminho/para/seu-backend.jar" com.example.sudoku.ui.SudokuApp
```

A UI procura pelas classes:

- `br.com.dio.model.Board` com construtor `Board(List<List<Space>>)` e métodos `reset()`, `gameIsFinished()`
- `br.com.dio.model.Space` com construtor `Space(int expected, boolean fixed)`, métodos `getActual()`, `setActual(Integer)`, `getExpected()`, `isFixed()`, `clearSpace()`

Se alguma assinatura for diferente, a UI cai no modo interno e ainda funciona.

## Controles
- Clique em uma célula e digite 1–9. `Backspace/Delete` limpa.
- Células **fixas** ficam bloqueadas.
- Erros ficam com borda vermelha (valor diferente do esperado).
- Barra superior: **Novo Jogo** (reinicia), **Limpar** (limpa não fixas), **Resolver** (preenche solução), **Verificar** (mostra status).

