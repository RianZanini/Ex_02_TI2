import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TesteSelect {

    public static void main(String[] args) {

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
}
