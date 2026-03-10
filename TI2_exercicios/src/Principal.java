import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UsuarioDAO dao = new UsuarioDAO();

        int op = 0;

        while (op != 5) {

            System.out.println("\n1 - Listar");
            System.out.println("2 - Inserir");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("5 - Sair");

            op = sc.nextInt();

            switch (op) {

                case 1:

                    dao.listar();

                break;

                case 2:

                    Usuario u = new Usuario();

                    sc.nextLine();

                    System.out.print("Nome: ");
                    u.setNome(sc.nextLine());

                    System.out.print("Email: ");
                    u.setEmail(sc.nextLine());

                    System.out.print("Idade: ");
                    u.setIdade(sc.nextInt());

                    dao.inserir(u);

                break;

                case 3:

                    Usuario u2 = new Usuario();

                    System.out.print("ID do usuário: ");
                    u2.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Novo nome: ");
                    u2.setNome(sc.nextLine());

                    System.out.print("Novo email: ");
                    u2.setEmail(sc.nextLine());

                    System.out.print("Nova idade: ");
                    u2.setIdade(sc.nextInt());

                    dao.atualizar(u2);

                break;

                case 4:

                    System.out.print("ID para excluir: ");
                    int id = sc.nextInt();

                    dao.excluir(id);

                break;
            }
        }

        sc.close();
    }
}