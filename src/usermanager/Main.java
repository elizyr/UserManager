package usermanager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserCRUD crud = new UserCRUD();
        int option;

        do {
            System.out.println("\n===== UserManager =====");
            System.out.println("1 - Criar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Buscar usuário por ID");
            System.out.println("4 - Atualizar usuário");
            System.out.println("5 - Deletar usuário");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    crud.create(new User(id, name, email));
                }

                case 2 -> crud.listAll();

                case 3 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    User user = crud.findById(id);
                    System.out.println(user != null ? user : "❌ Usuário não encontrado.");
                }

                case 4 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Novo nome: ");
                    String name = sc.nextLine();

                    System.out.print("Novo email: ");
                    String email = sc.nextLine();

                    crud.update(id, name, email);
                }

                case 5 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    crud.delete(id);
                }

                case 0 -> System.out.println("👋 Encerrando aplicação...");

                default -> System.out.println("⚠️ Opção inválida.");
            }

        } while (option != 0);

        sc.close();
    }
}