# Verificador de Balanceamento de Parênteses

Este projeto Java implementa um algoritmo baseado em Pilha (Stack) para determinar se os parênteses em uma determinada string estão corretamente balanceados.

## 🎯 Visão Geral do Problema

Dada uma `String` de entrada, o algoritmo deve retornar:
* **"1"**: Se todos os parênteses `(` e `)` estiverem corretamente balanceados.
* **"0"**: Se os parênteses não estiverem balanceados.
* **"1"**: Se a string não contiver nenhum parêntese.

### Exemplos

| Entrada | Saída |
| :--- | :--- |
| `str = (hello (world))` | `1` |
| `str = ((hello (world))` | `0` |
| `str = hello world` | `1` |
| `str = )hello(` | `0` |

## 🧠 Como Funciona: A Abordagem da Pilha

A solução usa uma estrutura de dados clássica chamada **Pilha** (em inglês, *Stack*). A melhor analogia para uma pilha é uma **pilha de pratos**: você só pode adicionar ou remover o prato do topo.

1.  **Iteração:** O algoritmo percorre a string de entrada, caractere por caractere.
2.  **Ignorar:** Qualquer caractere que não seja `(` ou `)` é ignorado.
3.  **Regra de Abertura `(`:** Ao encontrar um parêntese de abertura `(`, nós o "empilhamos" (como adicionar um prato no topo da pilha).
4.  **Regra de Fechamento `)`:** Ao encontrar um parêntese de fechamento `)`, nós tentamos "desempilhar" (remover um prato do topo).

### Condições de Sucesso e Falha

* **Falha 1: Fechar sem Abrir.** Se encontrarmos um `)` e a pilha já estiver **vazia** (sem pratos para remover), significa que há um `)` sobrando. **Resultado: "0"**.
* **Falha 2: Abrir sem Fechar.** Se chegarmos ao **final da string** e a pilha **não** estiver vazia (sobraram pratos), significa que há um `(` que nunca foi fechado. **Resultado: "0"**.
* **Sucesso:** Se chegarmos ao **final da string** e a pilha estiver **vazia**, significa que cada `(` teve um `)` correspondente na ordem correta. **Resultado: "1"**.

## 🏗️ Estrutura do Projeto (POO)

O projeto é dividido em duas classes, seguindo o **Princípio da Responsabilidade Única (SRP)**:

* `src/Main.java`: **Ponto de Entrada (Orquestrador)**
    * Responsabilidade: Iniciar a aplicação, receber a string de entrada dos argumentos da linha de comando e coordenar as outras classes. Ela chama o `ParenthesisBalancer` para fazer o trabalho real.

* `src/ParenthesisBalancer.java`: **Lógica de Negócios (O Algoritmo)**
    * Responsabilidade: Contém a lógica principal do algoritmo. Ela sabe *como* verificar o balanceamento, mas não se importa de *onde* a string veio (linha de comando, arquivo, etc.).

## 🚀 Como Compilar e Executar

Siga estes passos para rodar o projeto localmente.

### 1. Estrutura de Arquivos

Certifique-se de que seu projeto está organizado com a seguinte estrutura de pastas:

/SeuProjetoParenteses/ ├── src/ │ ├── Main.java │ └── ParenthesisBalancer.java │ └── README.md

### 2. Crie os Arquivos de Código-Fonte

Coloque os dois arquivos (`Main.java` e `ParenthesisBalancer.java`) dentro da pasta `src/`. Certifique-se de que os nomes dos arquivos correspondam exatamente aos nomes das classes (incluindo `P` e `B` maiúsculos em `ParenthesisBalancer`).

### 3. Compile

Abra seu terminal ou prompt de comando e navegue até a **pasta raiz** do seu projeto (a pasta que contém `src/`).
Execute o seguinte comando para compilar todos os arquivos `.java`:

```bash
javac src/*.java
```
### 4. Execute

No mesmo terminal, execute o programa usando o comando java. Você deve passar a string que deseja testar como um argumento.

⚠️ IMPORTANTE: Você deve colocar a string de entrada entre aspas duplas ("...") para que o terminal a trate como um único argumento, especialmente se ela contiver espaços ou parênteses.

```bash
java -cp src Main "SUA_STRING_AQUI"
```

Nota: O comando -cp src (Classpath) informa ao Java para procurar os arquivos .class compilados dentro da pasta src.

### Exemplos de Saída

```bash
# Exemplo 1 (Balanceado)
$ java -cp src Main "(hello (world))"
Entrada: (hello (world))
Saida: 1

# Exemplo 2 (Não balanceado)
$ java -cp src Main "((hello (world))"
Entrada: ((hello (world))
Saida: 0

# Exemplo 3 (Sem parênteses)
$ java -cp src Main "hello world"
Entrada: hello world
Saida: 1
```