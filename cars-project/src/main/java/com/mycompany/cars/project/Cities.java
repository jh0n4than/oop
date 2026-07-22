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
    public class Cities {
        private int id;
        private String name;
        private String code;
        private String abbrev;
        private String country;
        private float latitude;
        private float longitude;
        private String status;
        private LocalDateTime createAt;
        private LocalDateTime updateAt;

    public Cities(){
    }
    
    public Cities(int id, 
              String name,
              String code, 
              String abbrev, 
              String country, 
              float latitude, 
              float longitude, 
              String status, 
              LocalDateTime createAt,
              LocalDateTime updateAt){
        this.id = id;
        this.name = name;     
        this.code = code;
        this.abbrev = abbrev;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.createAt = createAt;
        this.updateAt = updateAt;
        
    }
    
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;    
    }    
         
    public void setName(String name){
        this.name = name;
    }
    
    public void setCode( String code){
        this.code = code;   
    }
    
    public void setAbbrev(String abbrev){
        this.abbrev = abbrev;
    }

    public void setCountry(String country){
        this.country = country;
    }
    
    public void setLatitude(float latitude){
        this.latitude = latitude;
    } 
    
    public void setLongitude(float longitude){
        this.longitude = longitude;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    public void setUpdateAt(LocalDateTime updateAt){
        this.updateAt = updateAt;
    }
    public void ListCities(){
        System.out.println("::: Choose one of the following cities ::: \n"
                         + "[1] San juan de pasto\n"
                         + "[2] Popayan\n"
                         + "[3] Santiago de cali\n"
                         + "[4] Huila\n"
                         + "[5] Tolima\n");
    }

    public void ListCity(){
        System.out.println("identifiaction number: " + id);
        System.out.println("city name: " + name );
        System.out.println("code: " + code);
        System.out.println("abbrev: " + abbrev);
        System.out.println("country: " + country);
        System.out.println("latitude : " + latitude);
        System.out.println("longitude: " + longitude);
        System.out.println("status: " + status);
        System.out.println("create at: " + createAt);
        if(updateAt != null){
            System.out.println("update at: " + updateAt);
        }
    }
}
