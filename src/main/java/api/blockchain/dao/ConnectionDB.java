package api.blockchain.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionDB {
    // Configurações de conexão
    private static final String URL = "jdbc:h2:~/blockchain_db;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";

    // Método para obter conexão com o banco de dados
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Método para inicializar o banco de dados e criar as tabelas necessárias
    public static void inicializarBanco() {
        // Cria a tabela de usuários se ela não existir
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS usuarios (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nome VARCHAR(255), " +
                    "cpf VARCHAR(14), " +
                    "idade INT)");

            System.out.println("Banco de dados pronto e tabelas criadas!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
