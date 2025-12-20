package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/agenda_contatos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "12345678";

    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao PostgreSQL", e);
        }
    }
    public static void main(String[] args) {
        try {
            Connection conn = getConexao();
            System.out.println("Conexão realizada com sucesso!");
            System.out.println(conn);
        } catch (Exception e) {
            System.out.println("Erro na conexão!");
            e.printStackTrace();
        }
    }
}
