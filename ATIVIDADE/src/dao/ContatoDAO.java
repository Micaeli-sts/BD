package dao;

import model.Contato;
import util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    public void salvar(Contato contato) {
        String sql = "INSERT INTO contato (nome, numero, cidade, uf) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getNumero());
            stmt.setString(3, contato.getCidade());
            stmt.setString(4, contato.getUf());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar contato", e);
        }
    }

    public List<Contato> listarTodos() {
        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT nome, numero, cidade, uf FROM contato";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Contato c = new Contato(
                        rs.getString("nome"),
                        rs.getString("numero"),
                        rs.getString("cidade"),
                        rs.getString("uf")
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar contatos", e);
        }

        return lista;
    }

    public List<Contato> listarPorUF(String uf) {
        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT nome, numero, cidade, uf FROM contato WHERE uf = ?";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, uf);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Contato c = new Contato(
                            rs.getString("nome"),
                            rs.getString("numero"),
                            rs.getString("cidade"),
                            rs.getString("uf")
                    );
                    lista.add(c);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar contatos por UF", e);
        }

        return lista;
    }
}