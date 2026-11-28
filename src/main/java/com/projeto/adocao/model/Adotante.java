package com.projeto.adocao.model;

public class Adotante {
   private int id;
   private String nome;
   private String cpf;

   public Adotante(int id, String nome, String cpf) {
      this.setID(id);
      this.setNome(nome);
      this.setCPF(cpf);
   }

   private void setID(int id) {
      this.id = id;
   }

   private void setNome(String nome) {
      this.nome = nome;
   }

   private void setCPF(String cpf) {
      this.cpf = cpf;
   }

   public int getID() {
      return this.id;
   }

   public String getNome() {
      return this.nome;
   }

   public String getCPF() {
      return this.cpf;
   }
}

