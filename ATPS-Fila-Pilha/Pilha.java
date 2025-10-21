//Classe Pilha implementando uma pilha de solicitações
class Pilha {
    //Ponteiro para o topo da pilha + tamanho da pilha (inicialmente 0)
    private NoPilha topo;
    int tamanho = 0;

    //Verifica se a pilha está vazia
    boolean vazia() {
        return tamanho == 0;
    }

    //Insere um novo valor no topo da pilha (incrementa o tamanho e retorna o novo tamanho)
    int insere(Solicitacao valor) {
        topo = new NoPilha(valor, topo);
        return ++tamanho;
    }

    //Remove o valor do topo da pilha e o retorna
    Solicitacao remove() {
        Solicitacao valor = topo.valor;
        topo = topo.proximo;
        tamanho--; //Decrementa o tamanho da pilha
        return valor;
    }

    //Imprime todos os valores da pilha por meio de um loop que percorre os nós
    void imprimir() {
        NoPilha item = topo;
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Posição: " + i);
            item.valor.imprimir();
            System.out.println();
            item = item.proximo;
        }
    }
}

//Classe Nó da Pilha utilizada na implementação da Pilha
class NoPilha {
    //Valor do nó + ponteiro para o próximo nó
    Solicitacao valor = null;
    NoPilha proximo = null;

    //Construtor do nó
    NoPilha(Solicitacao valor,  NoPilha proximo) {
        this.valor = valor;
        this.proximo = proximo;
    }
}

//Classe Solicitacao representando uma solicitação com ID, descrição e data/hora, ela é utilizada no Nó, que então é utilizada na Pilha
class Solicitacao {
    //Atributos da solicitação
    String id;
    String descricao;
    String dataHora;

    //Construtor da solicitação
    Solicitacao(String id, String descricao, String dataHora) {
        this.id = id;
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    //Imprime os detalhes da solicitação
    void imprimir() {
        System.out.println("ID: " + id);
        System.out.println("Descrição: " + descricao);
        System.out.println("Data e Hora: " + dataHora);
    }
}