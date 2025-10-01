/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.biblioteca.models;

import java.time.LocalDate;

/**
 *
 * @author cesar
 */
public class Livro {
    private Long id;
    private String titulo;
    private String autor;
    private String editora;
    private LocalDate data_publicacao;
    private String genero;
    private Long fornecedor_id;
    private int quantidade;

    public Livro() {
    
    }

    public Livro(Long id, String titulo, String autor, String editora, LocalDate data_publicacao, String genero, Long fornecedor_id, int quantidade) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.data_publicacao = data_publicacao;
        this.genero = genero;
        this.fornecedor_id = fornecedor_id;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }
    
    public LocalDate getData() {
        return data_publicacao;
    }
    
    public void setData(LocalDate data_publicacao) {
        this.data_publicacao = data_publicacao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Long getFornecedorId() {
        return fornecedor_id;
    }
    
    public void setFornecedorId(Long id) {
        this.fornecedor_id = id;
    }
    
    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidadeDisponivel(int quantidade) {
        this.quantidade = quantidade;
    }

    public void diminuirQuantidadeDisponivel() {
        if (this.quantidade > 0) {
            this.quantidade--;
        }
    }

    public void aumentarQuantidadeDisponivel() {
        this.quantidade++;
    }

    public void exibirInformacoes() {
        System.out.println("ID: " + this.id);
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Editora: " + this.editora);
        System.out.println("Data de publicação: " + this.data_publicacao);
        System.out.println("Gênero: " + this.genero);
        System.out.println("Quantidade Disponível: " + this.quantidade);
    }
}
