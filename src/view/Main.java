package view;


import dao.UsuarioDAO;
import dao.TarefaDAO;
import dao.BlocoDeNotasDAO;
import model.Usuario;
import model.Tarefa;
import java.util.*;
import java.sql.Date;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Usuario usuarioLogado = null;

        System.out.println("Sistema de Tarefas e Bloco de Notas");

        while (usuarioLogado == null) {
            System.out.println("[1] Cadastrar | [2] Login");
            int opc = sc.nextInt();
            sc.nextLine();

            if (opc == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Senha: ");
                String senha = sc.nextLine();

                Usuario u = new Usuario(nome, email, senha);
                if (UsuarioDAO.cadastrar(u)) {
                    System.out.println("Cadastro realizado com sucesso.");
                } else {
                    System.out.println("Erro ao cadastrar usuário.");
                }
            } else if (opc == 2) {
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Senha: ");
                String senha = sc.nextLine();

                usuarioLogado = UsuarioDAO.login(email, senha);
                if (usuarioLogado == null) {
                    System.out.println("Email ou senha incorretos.");
                } else {
                    System.out.println("Bem-vindo, " + usuarioLogado.getNome() + "!");
                }
            }
        }

        int opcao;
        do {
            System.out.println("\n[1] Adicionar tarefa | [2] Ver bloco de notas | [3] Editar bloco de notas | [4] Ver tarefas | [0] Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Título da tarefa: ");
                    String titulo = sc.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();
                    System.out.print("Data (AAAA-MM-DD): ");
                    String data = sc.nextLine();

                    Tarefa t = new Tarefa(usuarioLogado.getId(), titulo, descricao, Date.valueOf(data));
                    TarefaDAO.adicionarTarefa(t);
                }

                case 2 -> {
                    String bloco = BlocoDeNotasDAO.carregarBloco(usuarioLogado.getId());
                    if (bloco.isEmpty()) {
                        System.out.println("Seu bloco de notas está vazio.");
                    } else {
                        System.out.println("\nSeu Bloco de Notas");
                        System.out.println(bloco);
                        System.out.println("---------------------------");
                    }
                }

                case 3 -> {
                    System.out.println("Digite o texto que deseja salvar no bloco de notas:");
                    String texto = sc.nextLine();
                    BlocoDeNotasDAO.salvarBloco(usuarioLogado.getId(), texto);
                }
                case 4 -> {
                    List<Tarefa> tarefas = TarefaDAO.listarTarefas(usuarioLogado.getId());
                    if (tarefas.isEmpty()) {
                        System.out.println("Você não possui tarefas cadastradas.");
                    } else {
                        System.out.println("\n--- Suas tarefas ---");
                        for (Tarefa t : tarefas) {
                            System.out.println("ID: " + t.getId());
                            System.out.println("Título: " + t.getTitulo());
                            System.out.println("Descrição: " + t.getDescricao());
                            System.out.println("Data: " + t.getDataTarefa());
                            System.out.println("------------------------");
                        }
                    }
                }

            }

        } while (opcao != 0);

        sc.close();
    }
}
