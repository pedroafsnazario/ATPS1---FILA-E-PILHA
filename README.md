# ATPS1---FILA-E-PILHA
Fila e Pilha para um sistema de gerenciamento de atendimento ao cliente 

## Alunos 👥
- Eduardo Zenere
- Pedro Antonio

## O Projeto
Criamos um projeto em Java primitivo que simula um sistema que gerencia atendimento ao cliente, a estrutura principal desse projeto é por meio da Fila(estrutura responsável para armazenar dados de clientes para atendimento)
e uma Pilha (estrutura responsável para armazenar dados de solicitação para pedidos).

Obs: o código está comentado


## O Código
Separamos eles em 3 files.
- Main.java
- Fila.java
- Pilha.java

### Main
A Parte principal do projeto aonde se executa o código, ele é composto por
- **Implementação**: Implementação do Scanner(função para Input), Fila, Pilha com as variáveis exemplo que tem na descrição da Tarefa do Ava
- **Menu interativo**: A estrutura do menu que criamos é a parte que um user executa e utiliza do código em si, ele é composto por um Switch e um Scanner, o Switch irá realizar um dos casos baseados no Input que o User inserir

### Fila
A estrutura Fila que é utilizada para visualizar e armazenar o Atendimento ao cliente, composta por
- **Lista Encadeada**: A base para a estrutura, possuí sua classe de nó e também seus ponteiros apropriados para uma fila (primeiro & ultimo).
- **Classe Atendimento**: Foi criada para implemeta-la nos nós. Ela possui todos os dados do cliente e é aplicada como um valor para o Nó da Fila.


### Pilha
A estrutura pilha que é utilizada para visualizar e armazenar a Solicitações de Pedidos, composta por
- **Lista Encadeada**: A base para a estrutura, possuí sua classe de nó e também seus ponteiros apropriados para uma Pilha (Topo).
- **Classe Solicitação**: Mesma condição que a Classe Atendimento, possui todos os dados de uma Solicitação de Pedido e é aplicada como um valor para o Nó da Pilha.

