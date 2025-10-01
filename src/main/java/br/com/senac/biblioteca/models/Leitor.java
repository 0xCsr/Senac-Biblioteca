/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.models;

/**
 *
 * @author cesar
 */
public class Leitor extends Usuario {

    private Long id;
    private String telefone;
    private String endereco;
    
    public Leitor() {
        super();
    }
    
    // O primeiro ID se trata da classe pai `Usuario` e o próximo se trata da classe filho 'Leitor'.
    public Leitor(Long usuario_id, Long leitor_id, String nome, String login, String senha, TipoUsuario permissao, String telefone, String endereco) {
        super(usuario_id, nome, login, senha, permissao);
        this.id = leitor_id;
        this.telefone = telefone;
        this.endereco = endereco;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    public Long getUsuarioId() {
        return super.getId();
    }
}
