package br.com.senac.biblioteca.DAO;


import br.com.senac.biblioteca.db.*;
import br.com.senac.biblioteca.models.Emprestimo;
import br.com.senac.biblioteca.models.TipoUsuario;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author cesar
 */
public class EmprestimoDAO {
    
    public ArrayList<Emprestimo> consultar(Long id, TipoUsuario tipo_usuario) {
        String sqlLeitor = "SELECT * FROM emprestimo WHERE leitor_id = ?";
        String sqlAdmin = "SELECT * FROM emprestimo";

        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        try (Connection conn = new Conexao().conectarDB();
             PreparedStatement prep = conn.prepareStatement(
                 tipo_usuario.equals(TipoUsuario.LEITOR) ? sqlLeitor : sqlAdmin)) {

            if (tipo_usuario.equals(TipoUsuario.LEITOR)) {
                prep.setLong(1, id);
            }

            try (ResultSet rs = prep.executeQuery()) {
                while (rs.next()) {
                    emprestimos.add(new Emprestimo(
                            rs.getLong("id"),
                            rs.getLong("leitor_id"),
                            rs.getLong("livro_id"),
                            rs.getDate("data_emprestimo").toLocalDate(),
                            rs.getDate("data_devolucao").toLocalDate()
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emprestimos;
    }
    
    public boolean criarEmprestimo(Long leitorId, Long livroId) {
    String sqlVerificaQuantidade = "select quantidade from livro where id = ?";
    String sqlInserirEmprestimo = "insert into emprestimo(leitor_id, livro_id, data_devolucao) values(?, ?, ?)";
    String sqlAtualizaQuantidade = "update livro set quantidade = quantidade - 1 where id = ?";

    try (Connection conn = new Conexao().conectarDB()) {
        try (PreparedStatement prep = conn.prepareStatement(sqlVerificaQuantidade)) {
            prep.setLong(1, livroId);
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    int quantidade = rs.getInt("quantidade");
                    if (quantidade <= 0) {
                        JOptionPane.showMessageDialog(null, "Livro indisponível. Faça uma reserva.");
                        return false;
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Livro não encontrado.");
                    return false;
                }
            }
        }

        LocalDate dataDevolucao = LocalDate.now().plusDays(7);
        Date sqlDataDevolucao = Date.valueOf(dataDevolucao);

        try (PreparedStatement prep = conn.prepareStatement(sqlInserirEmprestimo)) {
            prep.setLong(1, leitorId);
            prep.setLong(2, livroId);
            prep.setDate(3, sqlDataDevolucao);
            prep.executeUpdate();
        }

        try (PreparedStatement prep = conn.prepareStatement(sqlAtualizaQuantidade)) {
            prep.setLong(1, livroId);
            prep.executeUpdate();
        }

        JOptionPane.showMessageDialog(null, "Empréstimo realizado com sucesso!");
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Erro ao realizar empréstimo.");
    }

    return false;
}

}
