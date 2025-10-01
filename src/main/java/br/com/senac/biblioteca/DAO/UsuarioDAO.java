/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.DAO;

import java.util.Optional;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

import at.favre.lib.crypto.bcrypt.*;

import br.com.senac.biblioteca.models.Usuario;
import br.com.senac.biblioteca.models.Leitor;
import br.com.senac.biblioteca.models.TipoUsuario;
import br.com.senac.biblioteca.db.Conexao;
import javax.swing.JOptionPane;

/**
 *
 * @author cesar
 */
public class UsuarioDAO {
    public boolean cadastrarUsuario(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        
        String sql = "insert into usuario(nome, login, senha, tipo_usuario) values (?, ?, ?, ?)";
        try (
            Connection conn = new Conexao().conectarDB();
            PreparedStatement prep = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            prep.setString(1, usuario.getNome());
            prep.setString(2, usuario.getLogin());
            prep.setString(3, BCrypt.withDefaults().hashToString(12, usuario.getSenha().toCharArray()));
            prep.setString(4, usuario.getTipoUsuario().toString());
            prep.executeUpdate();
            
            try (ResultSet rs = prep.getGeneratedKeys()) {
                if (rs.next()) {
                    long id = rs.getLong("id");
                    
                    if (usuario instanceof Leitor leitor) {
                        try (PreparedStatement ps = conn.prepareStatement("insert into leitor(usuario_id, telefone, endereco) values(?, ?, ?)")) {
                            ps.setLong(1, id);
                            ps.setString(2, leitor.getTelefone());
                            ps.setString(3, leitor.getEndereco());
                            ps.executeUpdate();
                        }
                    }
                }
            }
            
            return true;
        } catch (SQLException sqle) {
            JOptionPane.showMessageDialog(null, sqle.getMessage());
        }
        
        return false;
    }
    
    public Optional<Usuario> login(String login) {
        if (login.isBlank()) return Optional.empty();
        
        String sql = "select id, nome, login, senha, tipo_usuario from usuario where login = ?";
        
        try (
            Connection conn = new Conexao().conectarDB();
            PreparedStatement prep = conn.prepareStatement(sql)
        ) {
            prep.setString(1, login);
            
            try (ResultSet rs = prep.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                
                Usuario u = new Usuario(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("login"),
                        rs.getString("senha"),
                        TipoUsuario.valueOf(rs.getString("tipo_usuario"))
                );
                
                if (u.getTipoUsuario().equals(TipoUsuario.LEITOR)) {
                    String sqlLeitor = "select * from leitor where usuario_id = ?";
                    
                    try (PreparedStatement p = conn.prepareStatement(sqlLeitor)) {
                        p.setLong(1, u.getId());
                        
                        try (ResultSet r = p.executeQuery()) {
                            if (r.next()) {
                                Leitor l = new Leitor(
                                        u.getId(),
                                        r.getLong("id"),
                                        u.getNome(),
                                        u.getLogin(),
                                        u.getSenha(),
                                        u.getTipoUsuario(),
                                        r.getString("telefone"),
                                        r.getString("endereco")
                                );
                                
                                return Optional.of(l);
                            }
                        }
                    }
                }
                return Optional.of(u);
            }
            
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        
        return Optional.empty();
    }
    
    private boolean jaExiste(String login) {
        String verificar = "select count(*) as qtd from usuario where login = ?";
        
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(verificar)) {
            prep.setString(1, login);
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    int qtd = rs.getInt("qtd");
                    if (qtd > 0) {
                        JOptionPane.showMessageDialog(null, "Já existe algum com esse login!");
                        return true;
                    } else {
                        return false;
                    }
                }
            }
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        return false;
    }
    
    public boolean cadastrarLeitor(Leitor leitor) {
        if (leitor == null) {
            return false;
        }
        
        if (jaExiste(leitor.getLogin())) {
            return false;
        }
        
        String sql = "insert into usuario(nome, login, senha, tipo_usuario) values(?, ?, ?, ?)";
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            String senha = BCrypt.withDefaults().hashToString(12, leitor.getSenha().toCharArray());
            
            prep.setString(1, leitor.getNome());
            prep.setString(2, leitor.getLogin());
            prep.setString(3, senha);
            prep.setString(4, "LEITOR");
            prep.executeUpdate();
            
            try (ResultSet rs = prep.getGeneratedKeys()) {
                if (rs.next()) {
                    long usuario_id = rs.getLong(1);
                    
                    String sqlLeitor = "insert into leitor(usuario_id, telefone, endereco) values(?, ?, ?)";
                    try (PreparedStatement p = conn.prepareStatement(sqlLeitor)) {
                        p.setLong(1, usuario_id);
                        p.setString(2, leitor.getTelefone());
                        p.setString(3, leitor.getEndereco());
                        p.executeUpdate();
                        
                        return true;
                    }
                }
            }
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        
        return false;
    }
    
    public boolean cadastrarBibliotecario(Usuario usuario) {
        if (usuario == null) {
            return false;
        }
        
        if (jaExiste(usuario.getLogin())) {
            return false;
        }
        
        String sql = "insert into usuario(nome, login, senha, tipo_usuario) values(?, ?, ?, ?)";
        try (Connection conn = new Conexao().conectarDB(); PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, usuario.getNome());
            prep.setString(2, usuario.getLogin());
            prep.setString(3, BCrypt.withDefaults().hashToString(12, usuario.getSenha().toCharArray()));
            prep.setString(4, "BIBLIOTECARIO");
            
            prep.executeUpdate();
            return true;
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
        return false; 
    }
}
