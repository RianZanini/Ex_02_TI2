import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    private static final String url = "jdbc:postgresql://localhost:5432/postgres";
    private static final String user = "postgres";
    private static final String password = "1234";

    public static Connection conectar() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado ao banco!");
        } catch (Exception e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }

        return conn;
    }
}