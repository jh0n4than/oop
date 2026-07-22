/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cars.project;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author jhona
 */
public class Users {
   private int id;
   private String firstName ;
   private String lastName;
   private String email;
   private String mobilePhone;
   private String address;
   private int age;
   private LocalDate birthDate;
   private int cityId;
   private String status;
   private LocalDateTime createdAt;
   private LocalDateTime updatedAt;
   
   public Users(
        int id, String firstName, String lastName , String email , String mobilePhone ,
        String address  ,  int age , LocalDate birthDate , int cityId ,  String status , LocalDateTime createdAt, LocalDateTime updatedAt 
   ){
     this.id = id;
     this.firstName = firstName;
     this.lastName = lastName;
     this.email = email;
     this.mobilePhone = mobilePhone;
     this.address = address;
     this.age = age;
     this.birthDate = birthDate;
     this.cityId = cityId;
     this.status = status;
     this.createdAt = createdAt;
     this.updatedAt = updatedAt;
   }
  
   public int getId(){
       return id;
   }
   
   public void setId(int id){
       this.id = id;
   }
   
   
   public void setFirstName(String firstName){
        this.firstName = firstName;
   }
   
   public void setLastName(String lastName){
       this.lastName = lastName;
   }
   
   public void setEmail(String email){
       this.email = email;
   }
   
   public void setMobilePhone(String mobilePhone){
       this.mobilePhone = mobilePhone;
   }
   
   public void setAddress(String address){
       this.address = address;
   }
   
   public void setAge(int age){
       this.age = age;
   }
   
   public void setBirthDate(LocalDate birthDate){
       this.birthDate = birthDate;
   }
   
   public void setCityId(int cityId){
       this.cityId = cityId;  
   }
   
   public void setStatus(String status){
       this.status = status;
   }
   
   public void setUpdatedAt(LocalDateTime updatedAt){
       this.updatedAt = updatedAt;
   }
   
   public void ListUsers(){
      System.out.println("id user: " + id);
      System.out.println("first name: " + firstName);
      System.out.println("last name: " + lastName);
      System.out.println("email: " + email);
      System.out.println("mobile phoine: " + mobilePhone);
      System.out.println("address: " + address);
      System.out.println("age: " + age);
      System.out.println("fecha de nacimiento: " + birthDate);
      System.out.println("city id: " + cityId);
      System.out.println("status: " + status);
      System.out.println("created at: " + createdAt);
      if(updatedAt != null){
          System.out.println("updated at: " + updatedAt);
      }       
      
   }
}


