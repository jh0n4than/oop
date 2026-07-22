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
public class vehicles {
    private int id;
    private String vin;
    private String plateNumber;
    private String model;
    private int year;
    private String color;
    private int mileage;
    private int brandId;
    private int cityId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public vehicles(){
    }
    
    public vehicles(
            int id,
            String vin,
            String plateNumber,
            String model,
            int year,
            String color,
            int mileage,
            int brandId,
            int cityId,
            String status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt){
    this.id = id;
    this.vin = vin;
    this.plateNumber = plateNumber;
    this.model = model;
    this.year = year;
    this.color = color;
    this.mileage = mileage;
    this.brandId = brandId;
    this.cityId = cityId;
    this.status = status;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
    }
    
    public int getId(){
        return id;
    }
    
    public void setVin(String vin){
        this.vin = vin;
    }
    
    public void setPlateNumber(String plateNumber){
        this.plateNumber = plateNumber;
    }
    
    public void setModel(String model){
        this.model = model;
    } 
    
    public void setYear(int year){
        this.year = year;
    }
    
    public void setColor(String color){
        this.color = color;
    }
    
    public void setMileage(int mileage){
        this.mileage = mileage;
    }
    
    public void setBrandId(int brandId){
        this.brandId = brandId;
    }
    
    public void setCityId(int cityId){
        this.cityId = cityId;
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
    
    
    
    
            
    public void listVehicles(){
    
       System.out.println("id: " + id 
               + "\nvin: " + vin
               + "\nPlate number: " + plateNumber
               + "\nmodel: " + model
               + "\nyear: " + year
               + "\ncolor: " + color
               + "\nmileage: " + mileage
               + "\nbrand id: " + brandId
               + "\ncity id: " + cityId
               + "\nstatus: " + status
               + "\ncreated at: " + createdAt
               );
       if(updatedAt != null){
                   System.out.println("updated at:" + updatedAt);
       }
               
                        
   }
    
}
