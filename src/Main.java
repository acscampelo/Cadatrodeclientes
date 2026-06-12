import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<cliente> listaClientes = new ArrayList<>();
        Scanner contadorId = new Scanner(System.in); // Usado para entradas numéricas se necessário
        Scanner teclado = new Scanner(System.in);     // Usado para textos
        int proximoId = 1;
        int opcao = 0;

        do {
            System.out.println("\n--- SISTEMA DE CADASTRO ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Excluir Cliente");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = teclado.nextInt();
            teclado.nextLine(); // Limpa o buffer do teclado

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome: ");
                    String nome = teclado.nextLine();
                    System.out.print("Digite o e-mail: ");
                    String email = teclado.nextLine();


                    cliente novoCliente = new cliente(proximoId, nome, email);
                    listaClientes.add(novoCliente);
                    System.out.println("Cliente cadastrado com sucesso! ID: " + proximoId);
                    proximoId++;
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE CLIENTES ---");
                    if (listaClientes.isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        for (cliente casdastrados : listaClientes) {
                            System.out.println(casdastrados);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID do cliente que deseja excluir: ");
                    int idExcluir = teclado.nextInt();
                    boolean removido = false;

                    for (int i = 0; i < listaClientes.size(); i++) {
                        if (listaClientes.get(i).getCpf() == idExcluir) {
                            listaClientes.remove(i);
                            System.out.println("Cliente removido com sucesso!");
                            removido = true;
                            break;
                        }
                    }
                    if (!removido) {
                        System.out.println("Cliente com ID " + idExcluir + " não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("Saindo do sistema... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 4);

        teclado.close();
    }
}
