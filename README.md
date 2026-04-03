# Desafio Técnico - Matriz (Java)

**O Problema:**
Escrever um algoritmo que receba como input uma matriz M x N. Se um elemento possuir o valor 0, todos os elementos da sua respectiva linha e coluna devem ser transformados em 0 também.

### A Solução e Minhas Decisões

**Abordagem Principal (Lógica):**
O algoritmo foi implementado utilizando dois arrays booleanos auxiliares (um para mapear as linhas e outro para as colunas). Essa estrutura verifica onde o número 0 aparece na matriz original e marca as regiões que precisam ser modificadas posteriormente. Essa abordagem usa complexidade **O(M x N)**.

**Otimização e Aprendizados:**
Durante a pesquisa e desenvolvimento do desafio, aprendi que é possível otimizar a memória utilizando a própria primeira linha e a primeira coluna da matriz de input como marcadores. No entanto, optei por entregar a versão com arrays booleanos por considerar que ela expressa o meu raciocínio lógico no atual momento de desenvolvimento, priorizando também uma ótima legibilidade do código.

**Tratamento de Exceções e Casos de Borda:**
Durante a programação, foquei em otimizar a experiência do usuário e evitar quebras no sistema. Implementei métodos de validação utilizando `Scanner.hasNextInt()` e checagem de valores.

### Passo a passo para a utilização:

1. **Pré-requisitos:** Certifique-se de ter o Java Development Kit (JDK 8 ou superior) instalado em sua máquina.
2. **Download:** Faça o clone deste repositório ou baixe o arquivo `Desafio.java`.
3. **Terminal:** Abra o terminal (ou prompt de comando) e navegue até a pasta onde o arquivo foi salvo.
4. **Compilação:** Compile o código executando o seguinte comando:
   ```bash
   javac Desafio.java
   ```
5. **Execução:** Após a compilação, execute o programa com o comando:
   ```bash
   java Desafio
   ```
6. **Interação:** O programa será iniciado no terminal. Basta seguir as instruções na tela para definir o tamanho da matriz e preenchê-la com os valores desejados (0 ou 1).