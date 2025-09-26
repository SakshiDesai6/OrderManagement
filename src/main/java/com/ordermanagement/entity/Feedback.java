package com.ordermanagement.entity;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name = "feedback")
public class Feedback {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String username; 
   private String message;
   private int rating; 
   private String submittedAt;
   
   public Feedback() {}
   public Feedback(String username, String message, int rating, String submittedAt) {
       this.username = username;
       this.message = message;
       this.rating = rating;
       this.submittedAt = submittedAt;
   }
   
   public int getId() {
       return id;
   }
   public String getUsername() {
       return username;
   }
   public String getMessage() {
       return message;
   }
   public int getRating() {
       return rating;
   }
   public String getSubmittedAt() {
       return submittedAt;
   }
   public void setId(int id) {
this.id = id;
   }
   public void setUsername(String username) {
       this.username = username;
   }
   public void setMessage(String message) {
       this.message = message;
   }
   public void setRating(int rating) {
       this.rating = rating;
   }
   public void setSubmittedAt(String submittedAt) {
       this.submittedAt = submittedAt;
   }
}