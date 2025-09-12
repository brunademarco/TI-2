package br.puc.bd.dao;

import br.puc.bd.model.Item;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ItemDAO {
	
	public List<Item> listar() {
        String sql = "SELECT id, nome, categoria, descricao FROM item ORDER BY id";
        List<Item> itens = new ArrayList<>();
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                itens.add(new Item(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("categoria"),
                        rs.getString("descricao")
                ));
            }
        } catch (SQLException e) { throw new RuntimeException("Erro ao listar itens", e); }
        return itens;
    }

    public Item buscarPorId(int id) {
        String sql = "SELECT id, nome, categoria, descricao FROM item WHERE id = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Item(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("categoria"),
                            rs.getString("descricao")
                    );
                }
            }
        } catch (SQLException e) { throw new RuntimeException("Erro ao buscar item", e); }
        return null;
    }

    public int inserir(Item item) {
        String sql = "INSERT INTO item (nome, categoria, descricao) VALUES (?, ?, ?) RETURNING id";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, item.getNome());
            ps.setString(2, item.getCategoria());
            ps.setString(3, item.getDescricao());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int idGerado = rs.getInt(1);
                    item.setId(idGerado);
                    return idGerado;
                }
            }
        } catch (SQLException e) { throw new RuntimeException("Erro ao inserir item", e); }
        return -1;
    }

    public boolean atualizar(Item item) {
        String sql = "UPDATE item SET nome = ?, categoria = ?, descricao = ? WHERE id = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, item.getNome());
            ps.setString(2, item.getCategoria());
            ps.setString(3, item.getDescricao());
            ps.setInt(4, item.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException("Erro ao atualizar item", e); }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM item WHERE id = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) { throw new RuntimeException("Erro ao excluir item", e); }
    }
}
