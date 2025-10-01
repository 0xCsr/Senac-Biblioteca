/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.DAO;

import br.com.senac.biblioteca.db.Conexao;
import br.com.senac.biblioteca.models.Devolucao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;

/**
 *
 * @author cesar
 */
public class DevolucaoDAO {
      public boolean devolverPorEmprestimoId(Long emprestimoId) {
        if (emprestimoId == null) return false;

        String sqlBusca = "SELECT leitor_id, livro_id FROM emprestimo WHERE id = ?";

        try (Connection conn = new Conexao().conectarDB();
            PreparedStatement prepBusca = conn.prepareStatement(sqlBusca)) {

            prepBusca.setLong(1, emprestimoId);

            try (ResultSet rs = prepBusca.executeQuery()) {
                if (rs.next()) {
                    Long leitorId = rs.getLong("leitor_id");
                    Long livroId = rs.getLong("livro_id");

                    Devolucao devolucao = new Devolucao();
                    devolucao.setLeitorId(leitorId);
                    devolucao.setLivroId(livroId);
                    devolucao.setDataDevolucao(LocalDate.now());

                    String sqlDevolucao = "INSERT INTO devolucao(leitor_id, livro_id, data_devolucao) VALUES(?, ?, ?)";
                    try (PreparedStatement prepDevolucao = conn.prepareStatement(sqlDevolucao)) {
                        prepDevolucao.setLong(1, devolucao.getLeitorId());
                        prepDevolucao.setLong(2, devolucao.getLivroId());
                        prepDevolucao.setDate(3, Date.valueOf(devolucao.getDataDevolucao()));
                        prepDevolucao.executeUpdate();
                    }
                    
                    String sqlUpdateLivro = "UPDATE livro SET quantidade = quantidade + 1 WHERE id = ?";
                    try (PreparedStatement prepLivro = conn.prepareStatement(sqlUpdateLivro)) {
                        prepLivro.setLong(1, livroId);
                        prepLivro.executeUpdate();
                    }

                    return true;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
      
    public ArrayList<Devolucao> devolucoes(Long leitor_id) {
        String sql = "select * from devolucao where leitor_id = ?";
        ArrayList<Devolucao> devolucoes = new ArrayList<>();
        
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setLong(1, leitor_id);
            
            try (ResultSet rs = prep.executeQuery()) {
                while (rs.next()) {
                    devolucoes.add(new Devolucao(
                            rs.getLong("id"),
                            rs.getLong("leitor_id"),
                            rs.getLong("livro_id"),
                            rs.getDate("data_devolucao").toLocalDate()
                    ));
                }
            }
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        
        return devolucoes;
    }
    
    public ArrayList<Devolucao> todos() {
        String sql = "select * from devolucao";
        ArrayList<Devolucao> devolucoes = new ArrayList<>();
        
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql)) {
            try (ResultSet rs = prep.executeQuery()) {
                while (rs.next()) {
                    devolucoes.add(new Devolucao(
                            rs.getLong("id"),
                            rs.getLong("leitor_id"),
                            rs.getLong("livro_id"),
                            rs.getDate("data_devolucao").toLocalDate()
                    ));
                }
            }
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        
        return devolucoes;
    }
}
