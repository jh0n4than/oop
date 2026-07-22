/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cars.project;

import java.time.LocalDateTime;

/**
 *
 * @author jhona
 */
public class brands {
    private int id;
    private String name;
    private String code;
    private String abbrev;
    private int cityId;
    private String  description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
            
    public brands(){
    }
    
    public brands(
        int id,
        String name,
        String code,
        String abbrev,
        int cityId,
        String description,
        String status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
            
    ){
        this.id = id;
        this.name = name;
        this.code = code;
        this.abbrev = abbrev;
        this.cityId = cityId;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        
    }
    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public void setCode(String code){
        this.code = code;
    }
    
    public void setAbbrev(String abbrev){
        this.abbrev = abbrev;
    }
    
    public void setCityId(int cityId){
        this.cityId = cityId;
    }
    
    public void setDescription(String description){
        this.description = description;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt = updatedAt;
    }
    
    
    
    public void  ListBrands(){
       System.out.println("::: Choose one of the following vehicle brands :::\n"
               + "[1] Toyota \n"
               + "[2] Mercedes \n"
               + "[3] Mazda \n"
               + "[4] Chevrolet \n"
               + "[5] Renault ");
   }  
   
   public void list(){
       System.out.println("id brand: " + id
               + "\nName brand: " + name
               + "\nCode: " + code
               + "\nAbbrev: " + abbrev
               + "\ncity id: " + cityId
               + "\nDescription: " + description 
               + "\nStatus: " + status
               + "\nCreated at:" + createdAt);
      if(updatedAt != null){
          System.out.println("updated: " + updatedAt);
      } 
   }
   
}
