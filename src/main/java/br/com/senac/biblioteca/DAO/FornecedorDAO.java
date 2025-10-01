/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.senac.biblioteca.models.Fornecedor;

import br.com.senac.biblioteca.db.Conexao;
import javax.swing.JOptionPane;

/**
 *
 * @author cesar
 */
public class FornecedorDAO {
    public boolean verificar(String cnpj, String telefone) {
        String verificar = "select count(*) as qtd from fornecedor where cnpj = ? or telefone = ?";
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(verificar)) {
            prep.setString(1, cnpj);
            prep.setString(2, telefone);
            
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    int qtd = rs.getInt("qtd");
                    return qtd == 0;
                }
            }
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        return false;
    }
    
    public boolean cadastrarFornecedor(Fornecedor fornecedor) {
        if (fornecedor == null) {
            return false;
        }
        
        if (!verificar(fornecedor.getCnpj(), fornecedor.getTelefone())) {
            JOptionPane.showMessageDialog(null, "CNPJ ou Telefone já cadastrado em outro fornecedor!");
            return false;
        }
        
        String sql = "insert into fornecedor(nome, cnpj, telefone) values(?,?,?)";
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, fornecedor.getNome());
            prep.setString(2, fornecedor.getCnpj());
            prep.setString(3, fornecedor.getTelefone());
            prep.executeUpdate();
            return true;
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        
        return false;
    }
}
