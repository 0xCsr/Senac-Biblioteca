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
public class Devolucao {
    private Long id;
    private Long leitorId;
    private Long livroId;
    private LocalDate dataDevolucao;

    public Devolucao() {
    }

    public Devolucao(Long id, Long leitorId, Long livroId, LocalDate dataDevolucao) {
        this.id = id;
        this.leitorId = leitorId;
        this.livroId = livroId;
        this.dataDevolucao = dataDevolucao;
    }

    public Long getId() {
        return id; 
    }
    
    public void setId(Long id) {
        this.id = id; 
    }

    public Long getLeitorId() {
        return leitorId; 
    }
    
    public void setLeitorId(Long leitorId) {
        this.leitorId = leitorId; 
    }

    public Long getLivroId() {
        return livroId; 
    }
    
    public void setLivroId(Long livroId) {
        this.livroId = livroId; 
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao; 
    }
    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao; 
    }
}
