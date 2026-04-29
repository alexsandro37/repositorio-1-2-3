
package br.ulbra.model;

import java.time.LocalDate;
import java.util.Date;




public class Cliente {
   private Long id;
   private String nomeCli;
   private String cpf;
   private LocalDate dataNasc;
   
   
   
   public Cliente(){
       
   }

    public Cliente(Long id, String nomeCli, String cpf, LocalDate dataNasc) {
        this.id = id;
        this.nomeCli = nomeCli;
        this.cpf = cpf;
        this.dataNasc = dataNasc;
    }

   

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeCli() {
        return nomeCli;
    }

    public void setNomeCli(String nomeCli) {
        this.nomeCli = nomeCli;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(LocalDate dataNasc) {
        this.dataNasc = dataNasc;
    }
   
   
}
