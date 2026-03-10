import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void listar() {

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM usuarios";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {

                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                int idade = rs.getInt("idade");

                System.out.println(id + " | " + nome + " | " + email + " | " + idade);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void inserir(Usuario u) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO usuarios (nome, email, idade) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getIdade());

            ps.executeUpdate();

            System.out.println("Usuário inserido!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void atualizar(Usuario u) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "UPDATE usuarios SET nome=?, email=?, idade=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, u.getNome());
            ps.setString(2, u.getEmail());
            ps.setInt(3, u.getIdade());
            ps.setInt(4, u.getId());

            ps.executeUpdate();

            System.out.println("Usuário atualizado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void excluir(int id) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "DELETE FROM usuarios WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Usuário removido!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}