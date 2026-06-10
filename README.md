# Documentação - Projeto Rangão Estoque

**Trabalho de Programação Orientada a Objetos (POO)**
**Integrantes:** Leonardo Napoles Silva Borba e Pedro Henrique Vieira Pedrosa
**Professora:** Amanda Danielle Lima de Oliveira
**Instituição:** Universidade FUMEC

---

## 1. Como surgiu a ideia do projeto

A ideia do sistema surgiu do Pedro, porque ele trabalha em um restaurante chamado Rangão e o estabelecimento precisava de um sistema para gerenciar o estoque dos produtos e controlar os pedidos que são feitos diretamente para os fornecedores. 

Então, nós decidimos construir o **Rangão Estoque**. O foco foi fazer um software que fosse útil de verdade para o dia a dia do restaurante, conectando o controle de produtos físicos, a base de fornecedores e o registro das compras.

--- 

## 2. Decisões de Modelagem (POO)

Nós montamos a estrutura do código seguindo as especificações, aplicando os conceitos de POO ensinados nas aulas e algumas coisas que aprendemos pesquisando por conta própria.

### 2.1. Abstração e Herança
Nós criamos uma classe abstrata chamada **`ItemEstoque`**. O objetivo dela é guardar a lógica básica de qualquer coisa que tenha quantidade no estoque e um valor em dinheiro. 
- A classe **`Produto`** herda (`extends`) de `ItemEstoque`. Isso significa que o produto reaproveita a lógica e os atributos (`quantAtual` e `vlrUnitario`) para evitar repetição de código.
- Também usamos herança na parte dos pedidos: a classe **`DetalhePedido`** estende **`Pedido`** para amarrar os itens na hora de fechar a compra.
- E, por padrão do JavaFX, nossa classe principal (`Principal`) herda de `Application`.

### 2.2. Interfaces
Criamos uma interface chamada **`IExibivel`**. Ela serve como um "contrato" no nosso código. 
- Nossas classes de modelo (**`Produto`**, **`Categoria`** e **`Fornecedor`**) implementam essa interface e são obrigadas a ter o método `getNomeExibicao()`. 
- Isso foi muito útil na hora de mostrar as coisas nas telas. Quando o JavaFX vai listar os fornecedores num `ComboBox`, por exemplo, ele puxa o padrão dessa interface. 

### 2.3. Encapsulamento
Todo o projeto foi feito com atributos `private` ou `protected` (quando tem herança). Ninguém consegue acessar ou bagunçar os dados de um Produto ou Fornecedor de fora da classe; a única forma de pegar ou mudar esses valores é passando pelos métodos `get` e `set`.

### 2.4. Polimorfismo

**Sobrescrita (Override):**
- Usamos o `@Override` no método `toString()` das classes `Produto`, `Fornecedor` e `Categoria`. Nós sobrescrevemos o padrão do Java para forçar ele a mostrar os nomes bonitinhos na tela, usando a nossa interface.
- Também sobrescrevemos métodos obrigatórios das classes abstratas e o `start()` da inicialização da tela.

**Sobrecarga (Overload):**
- Na classe **`ItemEstoque`**, nós criamos duas versões do método de calcular o dinheiro. Uma faz o normal (`calcularValorTotalEstoque()`) e a outra (`calcularValorTotalEstoque(float taxaAcrescimo)`) aceita um parâmetro de taxa para calcular com impostos ou margem extra. 
- Também fizemos sobrecarga nos construtores do `Fornecedor` e na classe `AlertUtils` para criar alertas diferentes.

### 2.5. Classe Final
Temos uma classe chamada **`AlertUtils`**, que a gente usa para gerar as caixinhas de aviso (sucesso, erro) na tela. Ela foi definida como **`public final class`**. A gente fez isso porque ela é só uma classe utilitária e não faz sentido nenhum outro arquivo do projeto tentar herdar dela.

---

## 3. Telas do Sistema e Interface Gráfica

Toda a parte visual foi construída com **JavaFX**. Tentamos fazer algo com cara de sistema atual, usando um tema escuro e transições de tela mais suaves feitas na mão, junto com um arquivo de estilo `styles.css`.

Resumo das nossas telas:
1. **TelaMenu (Menu Principal)**: É a tela inicial com botões para acessar todas as outras áreas do sistema.
2. **Telas de Cadastro Básico**: 
   - `TelaAddCategoria` e `TelaAddFornecedor`: Telas simples de entrada de dados, com validação para não deixar salvar campo em branco.
3. **TelaAddProduto (A tela de composição)**: Essa tela é mais completa. Na hora de cadastrar o produto, o usuário puxa no menu o Fornecedor e a Categoria que já estão salvos no banco.
4. **TelaAddDetalhePedido (A junção)**: Aqui é onde o restaurante fecha um pedido com os fornecedores. A tela junta o Produto com o Pedido de compra em si.
5. **TelaConsulta e TelaRelatorio**: São as telas com tabelas visuais (`TableView`) e os **filtros de pesquisa**. Você pode digitar um nome e a tabela atualiza na hora consultando o banco de dados.

---

## 4. Funcionamento do Banco de Dados

Nosso projeto está conectado a um banco de dados relacional **SQL Server**, usando o padrão DAO (Data Access Object) via JDBC.

A conexão é feita na classe `Conexao` usando blocos seguros de `try-catch` e `PreparedStatement`, para evitar qualquer problema de conexão.

**Estrutura das Tabelas:**
Nós criamos 5 tabelas interligadas:
- **CATEGORIA**
- **FORNECEDOR**
- **PRODUTOS** (Essa tem chaves estrangeiras que apontam para a categoria e o fornecedor).
- **PEDIDOS**
- **DETALHE_PEDIDO** e **MOVIMENTACAO** (Tabelas que cuidam do histórico de compras e controle lógico do que entrou e saiu).

Para testar o sistema, nós criamos um arquivo chamado `seed_dados_teste.sql`. Este arquivo reseta o banco e popula com dados de atacadistas que entregam em BH para simular o Rangão funcionando de verdade.
