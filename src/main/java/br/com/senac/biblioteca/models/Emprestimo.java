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
public class Emprestimo {
    private Long id;
    private Long leitor_id;
    private Long livro_id;
    private LocalDate data_emprestimo; // Só método get. O próprio SQL gerará.
    private LocalDate data_devolucao; // Padrão será 7 dias.
    
    public Emprestimo() {
        
    }
    
    public Emprestimo(Long id, Long leitor_id, Long livro_id, LocalDate data_emprestimo, LocalDate data_devolucao) {
        this.id = id;
        this.leitor_id = leitor_id;
        this.livro_id = livro_id;
        this.data_emprestimo = data_emprestimo;
        this.data_devolucao = data_devolucao;
    }
    
    public Long getId() {
        return id;
    }
    
    public Long getLeitorId() {
        return leitor_id;
    }
    
    public Long getLivroId() {
        return livro_id;
    }
    
    public LocalDate getDataEmprestimo() {
        return data_emprestimo;
    }
    
    public LocalDate getDataDevolucao() {
        return data_devolucao;
    }
    
    public void setDataDevolucao(LocalDate data_devolucao) {
        this.data_devolucao = data_devolucao;
    }
}
