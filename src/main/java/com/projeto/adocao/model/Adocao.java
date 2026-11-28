package com.projeto.adocao.model;

import java.util.Date;

public class Adocao {
   private int id;
   private int idAnimal;
   private int idAdotante;
   private Date data;

   public Adocao(int id, Animal pet, Adotante fulano, Date data) {
      this.setID(id);
      this.setIDAnimal(pet.getID());
      this.setIDAdotante(fulano.getID());
      this.setData(data);
   }

   private void setID(int id) {
      this.id = id;
   }

   private void setIDAnimal(int id) {
      this.idAnimal = id;
   }

   private void setIDAdotante(int id) {
      this.idAdotante = id;
   }

   private void setData(Date data) {
      this.data = data;
   }

   public int getID() {
      return this.id;
   }

   public int getIDAnimal() {
      return this.idAnimal;
   }

   public int getIDAdotante() {
      return this.idAdotante;
   }

   public Date getData() {
      return this.data;
   }
}
