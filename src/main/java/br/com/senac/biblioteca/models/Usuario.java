/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.models;

/**
 * 
 * @author cesar
 */

public class Usuario {
    
    private Long id;
    private String nome;
    private String login;
    private String senha;
    private TipoUsuario permissao;
    
    public Usuario() {
        
    }
    
    public Usuario(Long id, String nome, String login, String senha, TipoUsuario permissao) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.permissao = permissao;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    public String getLogin() {
        return login;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public void setTipoUsuario(TipoUsuario permissao) {
        this.permissao = permissao;
    } 
    
    public TipoUsuario getTipoUsuario() {
        return permissao;
    }
}
