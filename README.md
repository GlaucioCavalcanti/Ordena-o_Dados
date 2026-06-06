# Repositório de Práticas de Algoritmos e Estrutura de Dados

Este repositório contém exercícios didáticos de leitura de arquivo, listas, filas, ordenação e estruturas de dados em Java. A estrutura foi organizada para separar o material de base de dados, leituras de arquivo, implementações de listas e filas, algoritmos de ordenação e práticas completas em pacotes Java.

## Estrutura do repositório

- `01-Base_Dados/` 🛰️
  - Contém arquivos de entrada usados pelas tarefas de leitura de arquivo.
  - Exemplo: `Clientes.txt`.

- `02-Leitura_Arquivos/` 📡
  - Exemplos de classes Java que demonstram leitura e processamento de dados a partir de arquivos.
  - Arquivos: `Leituraarq.java`, `Leituraarq2.java`, `Lerarquivo3.java`.

- `03-Listas_Filas/` 🧠
  - Exemplos de implementação de estruturas de dados lineares.
  - Arquivos: `Lista_Escola.java`, `Lista_Escola2.java` e seus respectivos arquivos de dados `Lista_Escola.txt`, `Lista_Escola2.txt`.

- `04-Algoritmo_Ordenação/` ⚙️
  - Exemplo de algoritmo de ordenação isolado.
  - Arquivo: `Buble.java`.

- `pratica_01/` 🧪
  - Pacote Java `pratica_01` com a implementação de ordenação de clientes.
  - Arquivo principal: `OrdenacaoClientes.java`.
  - Utiliza o arquivo de dados em `01-Base_Dados/Clientes.txt`.

- `pratica_02/` 📟
  - Pacote Java `pratica_02` com a implementação de um gerenciador de atendimento.
  - Arquivo principal: `GerenciadorAtendimento.java`.

- `pratica_03/` 🤖
  - Pacote Java `pratica_03` com implementação de Árvore AVL.
  - Arquivos principais: `MainPratica3.java`, `ArvoreAVL.java`, `No.java`.
  - Demonstra separação clara entre a execução do programa e a lógica da estrutura de dados.

## Por que `pratica_03` está separada em três arquivos?

A divisão em `MainPratica3.java`, `ArvoreAVL.java` e `No.java` representa Arquitetura de Software e Boas Práticas porque cada arquivo tem uma responsabilidade única:

- `MainPratica3.java` 🚀
  - Responsável pelo ponto de entrada do programa.
  - Lê dados, chama métodos da árvore AVL e exibe resultados.
  - Mantém o código de execução separado da lógica da estrutura.

- `ArvoreAVL.java` 🌳
  - Contém toda a lógica de inserção, balanceamento e percursos da Árvore AVL.
  - É a camada de domínio que implementa o comportamento da estrutura de dados.
  - Facilita testes e manutenção porque a árvore está encapsulada em uma classe isolada.

- `No.java` 🔗
  - Define a estrutura de nó usada pela Árvore AVL.
  - Armazena valores e referências para os nós filhos.
  - Evita acoplamento entre a estrutura de dados e o código de controle.

Essa organização demonstra:

- Single Responsibility Principle (SRP)
- Modularidade e separação de responsabilidades
- Reutilização e manutenção mais fácil
- Código mais legível e escalável

## Descrição dos códigos principais

### `pratica_01/OrdenacaoClientes.java` 📂

- Implementa a leitura de um arquivo de clientes.
- Armazena os dados em vetores paralelos de código, nome e país.
- Ordena os registros pelo campo `nome` usando o algoritmo Bubble Sort.
- Exibe a lista antes e depois da ordenação.
- O pacote declarado no arquivo é `pratica_01`, portanto a classe deve ser executada com este namespace.

### `pratica_02/GerenciadorAtendimento.java` 📋

- Implementa um gerenciador de filas de atendimento.
- Contém lógica para fila comum e fila preferencial.
- O pacote declarado no arquivo é `pratica_02`, portanto a classe deve ser executada com este namespace.

### `pratica_03/MainPratica3.java` 🧠

- Ponto de entrada da prática de Árvore AVL.
- Usa `ArvoreAVL` para inserir nós e mostrar o resultado.
- Demonstra separação entre interface de execução e lógica de estrutura.

### `pratica_03/ArvoreAVL.java` 🌳

- Implementa a árvore AVL e o balanceamento automático.
- Contém os métodos necessários para rotacionar e equilibrar a árvore.
- A responsabilidade da árvore está isolada nesta classe.

### `pratica_03/No.java` 🔗

- Define a classe de nó utilizada pela árvore AVL.
- Armazena chaves, alturas e referências aos filhos.
- Mantém a estrutura de dados independente do código de controle.

## Como executar os programas no terminal

Para executar qualquer classe Java neste repositório, utilize o terminal dentro do diretório `Ordenação_Dados`.

### 1. Compilar o código

No PowerShell, execute:

```powershell
cd "H:\Meu Drive\Material Didático\ESUDA_ADS\2026_1\Algorítmo e Estrutura de Dados\Atividades\Leitura_Arquivo\Ordenação_Dados"
javac pratica_01/OrdenacaoClientes.java
javac pratica_02/GerenciadorAtendimento.java
javac pratica_03/MainPratica3.java pratica_03/ArvoreAVL.java pratica_03/No.java
```

### 2. Executar a classe da prática 01

```powershell
java -cp . pratica_01.OrdenacaoClientes
```

### 3. Executar a classe da prática 02

```powershell
java -cp . pratica_02.GerenciadorAtendimento
```

### 4. Executar a classe da prática 03

```powershell
java -cp . pratica_03.MainPratica3
```

## Observações importantes

- Garanta que o Java esteja instalado e que o comando `java` e `javac` estejam disponíveis no PATH do sistema.
- O diretório de trabalho deve ser `Ordenação_Dados`, pois os caminhos relativos de arquivo são definidos em relação a essa raiz.
- Se houver arquivos `.class` existentes, eles são artefatos de compilação. Eles podem ser excluídos ou ignorados se for necessário recompilar do zero.

## Recomendações de organização

- Mantenha a estrutura de pacotes (`pratica_01`, `pratica_02`, `pratica_03`) consistente com os diretórios correspondentes.
- Evite nomes de pasta que comecem com dígitos ou contenham caracteres inválidos para pacotes Java.
- Documente cada novo exercício em uma seção separada do `README.md` para facilitar a navegação acadêmica.
