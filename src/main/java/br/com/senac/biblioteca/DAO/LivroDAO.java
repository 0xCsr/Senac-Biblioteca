/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.DAO;

import br.com.senac.biblioteca.db.Conexao;
import br.com.senac.biblioteca.models.Livro;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author cesar
 */
public class LivroDAO {
    public boolean verificarFornecedor(Long id) {
        if (id <= 0) return false;
        
        String sql = "select count(*) as qtd from fornecedor where id = ?";
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setLong(1, id);

            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    int qtd = rs.getInt("qtd");
                    return qtd > 0;
                }
            }
        } catch (SQLException sqle) {
            sqle.printStackTrace();
    }

    return false;
        
    }
    
    public boolean cadastrarLivro(Livro livro) {
        String sql = "insert into livro(titulo, autor, editora, data_publicacao, genero, fornecedor_id, quantidade) values(?,?,?,?,?,?,?)";
        
        if (!verificarFornecedor(livro.getFornecedorId())) {
            JOptionPane.showMessageDialog(null, "ID Fornecedor não existe!");
            return false;
        }
        
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, livro.getTitulo());
            prep.setString(2, livro.getAutor());;
            prep.setString(3, livro.getEditora());
            prep.setDate(4, Date.valueOf(livro.getData()));
            prep.setString(5, livro.getGenero());
            prep.setLong(6, livro.getFornecedorId());
            prep.setInt(7, livro.getQuantidade());
            
            prep.executeUpdate();
            
            return true;
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        
        return false;
    }
    
    public ArrayList<Livro> listarTodosLivros() {
        String sql = "SELECT * FROM livro";
        ArrayList<Livro> livros = new ArrayList<>();

        try (Connection conn = new Conexao().conectarDB();
             PreparedStatement prep = conn.prepareStatement(sql);
             ResultSet rs = prep.executeQuery()) {

            while (rs.next()) {
                livros.add(new Livro(
                    rs.getLong("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("editora"),
                    rs.getDate("data_publicacao").toLocalDate(),
                    rs.getString("genero"),
                    rs.getLong("fornecedor_id"),
                    rs.getInt("quantidade")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return livros;
    }
}
