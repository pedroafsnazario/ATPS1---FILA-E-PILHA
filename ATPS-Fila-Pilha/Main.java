import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//Main class
public class Main {
    //Scanner para os inputs
    static Scanner leitor = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.println("Bem vindo ao sistema de atendimento!\n\n");
        //Criação da fila e pilha
        Fila fila = new Fila();
        Pilha pilha = new Pilha();

        //Adicionando atendimentos iniciais na fila
        fila.insere(new Atendimento("CLI001", "Maria Silva", "Dúvida sobre produto"));
        fila.insere(new Atendimento("CLI002", "João Souza", "Reclamação de serviço"));
        fila.insere(new Atendimento("CLI003", "Ana Costa", "Solicitação de reembolso"));
        fila.insere(new Atendimento("CLI004", "Pedro Alves", "Informações de entrega"));
        fila.insere(new Atendimento("CLI005", "Carla Dias", "Agendamento de visita"));
        fila.insere(new Atendimento("CLI006", "Lucas Martins", "Alteração de pedido"));
        fila.insere(new Atendimento("CLI007", "Patrícia Rocha", "Cancelamento de contrato"));
        fila.insere(new Atendimento("CLI008", "Rafael Lima", "Renovação de assinatura"));
        fila.insere(new Atendimento("CLI009", "Fernanda Gomes", "Suporte para instalação"));
        fila.insere(new Atendimento("CLI010", "Carlos Eduardo", "Pedido de orçamento"));

        //Adicionando solicitações iniciais na pilha
        pilha.insere(new Solicitacao("REQ001", "Instalação de software", "2024-08-20 10:30"));
        pilha.insere(new Solicitacao("REQ002", "Manutenção preventiva", "2024-08-20 11:00"));
        pilha.insere(new Solicitacao("REQ003", "Atualização de sistema", "2024-08-20 11:30"));
        pilha.insere(new Solicitacao("REQ004", "Suporte técnico", "2024-08-20 12:00"));
        pilha.insere(new Solicitacao("REQ005", "Troca de equipamento", "2024-08-20 12:30"));
        pilha.insere(new Solicitacao("REQ006", "Consulta de garantia", "2024-08-20 13:00"));
        pilha.insere(new Solicitacao("REQ007", "Reparo de impressora", "2024-08-20 13:30"));
        pilha.insere(new Solicitacao("REQ008", "Configuração de rede", "2024-08-20 14:00"));
        pilha.insere(new Solicitacao("REQ009", "Restauração de dados", "2024-08-20 14:30"));
        pilha.insere(new Solicitacao("REQ010", "Consulta técnica", "2024-08-20 15:00"));

        //Loop principal para o user interagir com o sistema, o loop acaba quando o user escolhe a opção de sair (que desabilita a variável finish)
        while(true){
            System.out.println("Para continuar, selecione uma opção:\n");
            System.out.println("(1) Adicionar pessoa na fila");
            System.out.println("(2) Atender");
            System.out.println("(3) Verificar fila");
            System.out.println("(4) Adicionar solicitacao");
            System.out.println("(5) Atender solicitacao");
            System.out.println("(6) Listar solicitacoes");
            System.out.println("(7) Sair");
            System.out.print("\nOpcao: ");

            int opcao = leitor.nextInt();
            boolean finish = false;

            System.out.println();
            //switch para escolher a ação baseada na opção escolhida pelo user
            switch (opcao) {
                case 1:
                    //CASO1 - Adicionar novo atendimento na fila
                    System.out.println("\nNovo atendimento\n");
                    Atendimento novo = new Atendimento(
                        lerString("Digite o identificador do atendimento"),
                        lerString("Digite o nome da pessoa a ser atendida"),
                        lerString("Digite a descriçao do atendimento")
                    );
                    fila.insere(novo);

                    System.out.println("\nAtendimento adicionado com sucesso!\n\n");
                    break;

                case 2:
                    //CASO2 - Remover atendimento da fila
                    if (fila.vazia()) {
                        System.out.println("Não existem pessoas na fila");
                        break;
                    }
                    Atendimento att = fila.remove();

                    System.out.println("Atendimento:\n");
                    att.imprimir();
                    System.out.println("\n\nAtendido com sucesso!\n");
                    break;

                case 3:
                    //CASO3 - Imprimir fila de atendimentos
                    System.out.println("Fila de atendimentos:\n");
                    fila.imprimir();
                    System.out.println();
                    break;

                case 4:
                    //CASO4 - Adicionar nova solicitação na pilha
                    System.out.println("Adicionar solicitação ao histórico:\n");

                    Solicitacao nova = new Solicitacao(
                        lerString("Digite o identificador da solicitação"),
                        lerString("Digite a descrição da solicitação"),
                        lerString("Digite a data do atendimento") + " " + lerString("Digite a hora do atendimento")
                    );
                    pilha.insere(nova);
                    break;

                case 5:
                    //CASO5 - Remover solicitação da pilha
                    if (pilha.vazia()) {
                        System.out.println("Não existem solicitações na pilha");
                        break;
                    }
                    Solicitacao sol = pilha.remove();

                    System.out.println("Solicitação:\n");
                    sol.imprimir();
                    System.out.println("\n\nAtendido com sucesso!\n");
                    break;

                case 6:
                    //CASO6 - Imprimir pilha de solicitações
                    System.out.println("Pilha de solicitações:\n");
                    pilha.imprimir();
                    System.out.println();
                    break;

                case 7:
                    //CASO7 - Sair do sistema
                    finish = true;
            }

            if(finish) return;
        }
    }

    //Método para ler strings do user
    static String lerString(String mensagem) {
        System.out.print(mensagem + ": ");
        return leitor.nextLine();
    }
}