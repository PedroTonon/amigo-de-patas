package com.projeto.adocao.model;

public class Animal {
   private int id;
   private String nome;
   private String especie;
   private String sexo;
   private int idade;
   private String porte;
    private String descricao;
   private String foto;
   private String status;

   public Animal(int id, String nome, String especie, String descricao, String sexo, int idade, String porte, String foto, String status) {
      this.setID(id);
      this.setNome(nome);
      this.setEspecie(especie);
      this.setDescricao(descricao);
      this.setSexo(sexo);
      this.setIdade(idade);
      this.setPorte(porte);
      this.setFoto(foto);
      this.setStatus(status);
   }

   private void setID(int id) {
      this.id = id;
   }

   private void setNome(String nome) {
      this.nome = nome;
   }

   private void setEspecie(String especie) {
      this.especie = especie;
   }

   private void setSexo(String sexo) {
      this.sexo = sexo;
   }

   private void setIdade(int idade) {
      this.idade = idade;
   }

   private void setPorte(String porte) {
      this.porte = porte;
   }

   private void setFoto(String foto) {
      this.foto = foto;
   }

   private void setStatus(String status) {
      this.status = status;
   }

   public void setDescricao(String descricao) {
      this.descricao = descricao;
   }

   public int getID() {
      return this.id;
   }

   public String getNome() {
      return this.nome;
   }

   public String getEspecie() {
      return this.especie;
   }

   public String getSexo() {
      return this.sexo;
   }

   public int getIdade() {
      return this.idade;
   }

   public String getPorte() {
      return this.porte;
   }

   public String getFoto() {
      return this.foto;
   }

   public String getStatus() {
      return this.status;
   }

   public String getDescricao() {
      return this.descricao;
   }
}

