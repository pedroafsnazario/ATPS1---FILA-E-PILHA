public class Fila {
    //Atributos da Fila, os ponteiros para o primeiro e o último nó, além do tamanho da fila
    ItemDinamico primeiro = null;
    ItemDinamico ultimo = null;
    int tamanho = 0;

    //Insere um novo valor no final da fila (incrementa o tamanho)
    void insere(Atendimento valor) {
        //cria-se um novo nó
        ItemDinamico novo = new ItemDinamico(valor, null);

        //verifica se a fila está vazia, se for o caso, o novo nó será o primeiro e o último
        if(primeiro == null) {
            primeiro = novo;
            ultimo = primeiro;
        } else {
            //caso contrário, o novo nó será adicionado ao final da fila
            ultimo.proximo = novo;
            ultimo = ultimo.proximo;
        }
        tamanho++; //incrementa o tamanho da fila
    }

    //Remove o valor do início da fila e o retorna
    Atendimento remove() {
        if(tamanho == 0) return null;
        tamanho--;
        ItemDinamico removido = primeiro;
        primeiro = primeiro.proximo;
        if(primeiro == null) ultimo = null;
        return removido.valor;
    }

    //Verifica se a fila está vazia
    boolean vazia() {
        return tamanho == 0;
    }

    //Imprime todos os valores da fila por meio de um loop que percorre os nós
    void imprimir() {
        ItemDinamico item = primeiro;
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Posição: " + i);
            item.valor.imprimir();
            System.out.println();
            item = item.proximo;
        }
    }
}

//Classe Nó da Fila utilizada na implementação da Fila
class ItemDinamico {
    Atendimento valor = null;
    ItemDinamico proximo = null;
    ItemDinamico(Atendimento valor,  ItemDinamico proximo) {
        this.valor = valor;
        this.proximo = proximo;
    }
}

//Classe Atendimento representando um atendimento com ID, nome e descrição, ela é utilizada no Nó, que então é utilizada na Fila
class Atendimento {
    String id;
    String nome;
    String descricao;
    //Construtor da classe Atendimento
    Atendimento(String id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }
    //Imprime os atributos do atendimento
    void imprimir() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
    }
}
