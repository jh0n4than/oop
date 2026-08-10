/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cars.project;

import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
//Para registrar la fecha y hora exacta
import java.time.LocalDateTime;
import java.util.ArrayList;
//(HashSet) es una de las clases más importantes de Java para almacenar colecciones de datos.
//Para entender qué hace, piensa en una bolsa donde solo puedes meter objetos únicos.
import java.util.HashSet;
// (InputMismatchException) ayuda a detectar si un dato ingresado no es un numero
import java.util.InputMismatchException;
import java.util.Random;
// (Set) Este mentodo nos ayuda a que un numero no se repita dos veces 
import java.util.Set;

//importaciones cities 

public class CarsProject {
    
    // El Set debe ser estático para que persista durante toda la ejecución 
    private static final Set <Integer> id_unico = new HashSet<>();
    private static final Random aleatorio = new Random();
    
    
    public static int unicoId(){
         int id;
        do{
          id = aleatorio.nextInt(Integer.MAX_VALUE); //(Integer.MAX_VALUE) nos muestra el valor maximos de un int // Lo usamos para que no se desborde y pase a numeros negativos 
         
        } while(!id_unico.add(id));   // El método .add() devuelve false si el ID ya existía
        return id;                   
    } 
    
    public static void mainMenu(){
        System.out.println("::: MAIN MENU ::: \n"
             + "[1] users \n"
             + "[2] cities \n"
             + "[3] Vehicles \n"
             + "[4] Brands \n"
             + "::: pres an option \n");
    }
    
    public static void usersMainMenu(){
        System.out.println("::: USERS MENU ::: \n"
                + "[1] Create/ register users \n"
                + "[2] List users \n"
                + "[3] Search user\n"
                + "[4] Update user\n"
                + "[5] Delete user\n"
                + "[6] Back to main menu\n"
                + "::: Pres an option: \n");
    }
    
    public static void citiesMainMenu(){
        System.out.println("::: CITIES MENU :::\n"
                + "[1] Create / register city\n"
                + "[2] List cities\n"
                + "[3] Seatch city\n"
                + "[4] Update city\n"
                + "[5] Delete city\n"
                + "[6] Back to main menu\n"
                + "::: Press an option: \n");
    }
    public static void vehiclesMainMenu(){
        System.out.println("::: VEHICLES MENU :::\n"
                           + "[1] Create / register vehicle\n"
                           + "[2] List vehicles \n"
                           + "[3] Search vehicle \n"
                           + "[4] Update vehicle \n"
                           + "[5] Delete vehicle \n"
                           + "[6] Back to main menu \n"
                           + "::: Press an option: \n");
    }
    
    public static void brandsMainMenu(){
        System.out.println("::: BRANDS MENU :::\n"
                + "[1] Created / register Brands\n"
                + "[2] List brands \n"
                + "[3] Search brand \n"
                + "[4] Updated brand \n"
                + "[5] Delete brand \n"
                + "[6] Back to main menu\n"
                + "::: Press an option: \n");
    }
    
    public  static int verifyId(){
        Scanner data = new Scanner(System.in);
        int id = 0;      
        try{
            id = data.nextInt() ;
            data.nextLine();          
        }catch(InputMismatchException e){
            System.out.println("Incorrect character error");
            data.nextLine();
        }     
        return id;
    }
    
    public static void main(String[] args) {
        // ArrayList users
        ArrayList<Users>user = new ArrayList<>();
        // ArrayList cities
        ArrayList<Cities>city =new ArrayList<>();
        //ArrayList vehicles
        ArrayList<vehicles>vehicle = new ArrayList<>();
        //ArrayList Brands
        ArrayList<brands>brand = new ArrayList<>();
        
        Scanner data = new Scanner(System.in);
        
        Random ram = new Random();
        
        //variables user
        String first_name , last_name , email , mobile_phone , address , status, res,  fecha_input;
        int opt , id , age , city_id , verify_id;
        boolean menu_status= true , opt_menu_status,  validate = false; boolean validate_else = false;
        LocalDateTime created_at , updated_at;
        LocalDate birth_date;
        
        //variables city
        String name, code, abbrev, country, status_city ;
        int id_city ;
        float latitude, longitude;
        LocalDateTime created_at_city, updated_at_city;
        
        //variables vehicles
        String vin, plate_number, model, color, status_vehicles, letras;
        int id_vehicle, year, mileage, brand_id ;
        LocalDateTime created_at_vehicle, updated_at_vehicle;
        
        //vatiables brands
        String name_brand, code_brand, abbrev_brand, description, status_brand;
        int id_brand;
        LocalDateTime created_at_brand, updated_at_brand;
        
        while(menu_status){
            mainMenu();
            opt = data.nextInt();
            data.nextLine();
            switch(opt){
                //users
                case 1:
                    opt_menu_status = true;
                    while(opt_menu_status){
                        usersMainMenu();
                        opt = data.nextInt();
                        data.nextLine();
                        switch(opt){
                            case 1:
                                do{
                                   System.out.println("::: REGISTER NEW USERS :::");
                               
                                   id = unicoId();
                                   
                                   System.out.println("First name: ");
                                   first_name = data.nextLine();
                                
                                   System.out.println("Last name: ");
                                   last_name = data.nextLine();
                                
                                   System.out.println("Email: ");
                                   email = data.nextLine();
                                   
                                   System.out.println("mobile phone: ");
                                   mobile_phone = data.nextLine();
                                
                                   System.out.println("address: ");
                                   address = data.nextLine();
                                   
                                   age = 0;
                                   try{
                                        System.out.println("age: ");
                                        age = data.nextInt();
                                        data.nextLine();
                                   }catch(InputMismatchException e){
                                       System.out.println("ERROR: Incorrect date format or non-existent date.");
                                   }
                                   
                                    birth_date = null;
                                   
                                    validate = false;
                                    while(!validate){
                                        System.out.println("Enter date of birth (dd/MM/yyyy)");
                                        fecha_input = data.nextLine();
                                        //Definimos el formato esperado (dd-mm-yyyy)
                                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                        try {
                                            //comvertimos el string a LocalDate 
                                            birth_date = LocalDate.parse(fecha_input , formato);
                                            validate = true;
                                        }catch(java.time.format.DateTimeParseException e){
                                            System.out.println("ERROR: Incorrect date format or non-existent date.");
                                        }   // try (intentar) Y catch (atrapar) nos ayudan a capturar un error al momento de probra codigo si la respuesta no es la indicafa
                                    }
                                   city_id = 0;
                                   validate = false;
                                   while(!validate){
                                        Cities c = new Cities();
                                        c.ListCities();
                                        try{
                                            
                                            city_id = data.nextInt();
                                            data.nextLine();
                                            validate = true;
                                        }catch(InputMismatchException e){
                                            System.out.println("Incorrect value entered");
                                            data.nextLine();
                                        }
                                        
                                   }
                                   
                                   status = "on";
                                   
                                   created_at = LocalDateTime.now();
                                  
                                   updated_at = null;   
                                   
                                   Users u = new Users(id, first_name, last_name, email, mobile_phone, address, age, birth_date, city_id, status, created_at, updated_at);
                                
                                   user.add(u);
                                   
                                   System.out.println("user successfully registered!");
                                   System.out.println("Do you want to register another user? (y/n)");
                                   res = data.nextLine();
                                }
                                while(res.equals("y"));
                                
                                break;
                            case 2:
                                System.out.println("::: LIST USERS REGISTRE :::");
                                    for(int i = 0 ; i < user.size() ; i+=1){
                                       System.out.println("user n°: " + (i+1));
                                       user.get(i).ListUsers();
                                    }
                                    System.out.println("Press any key to continue");
                                    res = data.nextLine();
                                break;
                            case 3:
                                System.out.print("::: SEARCH USER :::\n");
                                
                                    System.out.println("Enter the document number to verify if the user exists");
                                    verify_id = verifyId();
                                    
                                    for(int i = 0 ; i < user.size(); i += 1){
                                    
                                        if(user.get(i).getId() == verify_id){
                                            validate_else = true;
                                            System.out.println("The user exists in the system!");
                                            System.out.println("user N°: " + (i+1));
                                            user.get(i).ListUsers();
                                        }
                                    }  
                                    if(!validate_else == false){
                                         System.out.println("user does not exist in the system");
                                        }
                                
                                    
                                System.out.println("Press a key to continue.");
                                res = data.nextLine();                              
                                
                                break; 
                            case 4:  
                                System.out.print("::: UPDATE USER :::\n");
                                System.out.println("Enter the document number\n");
                                verify_id = verifyId();
                                
                                for(int i = 0; i < user.size(); i +=1){
                                    if(user.get(i).getId() == verify_id){
                                        validate_else = true;
                                        System.out.println("user data currently\n"
                                                           + "user n°: " + (i+1));
                                        user.get(i).ListUsers();
                                        
                                        System.out.println("First name: ");
                                        first_name = data.nextLine();
                                        user.get(i).setFirstName(first_name);
                                        
                                        System.out.println("last name: ");
                                        last_name = data.nextLine();
                                        user.get(i).setLastName(last_name);
                                        
                                        System.out.println("Email: ");
                                        email = data.nextLine();
                                        user.get(i).setEmail(email);
                                        
                                        
                                        
                                        System.out.print("mobile phone: ");
                                        mobile_phone = data.nextLine();
                                        user.get(i).setMobilePhone(mobile_phone);
                                        
                                        System.out.println("Address: ");
                                        address = data.nextLine();
                                        user.get(i).setAddress(address);
                                        
                                        age = 0;
                                        try{
                                            System.out.println("age: ");
                                            age = data.nextInt();
                                            data.nextLine();
                                            user.get(i).setAge(age);
                                        }catch(InputMismatchException e){
                                            System.out.println("ERROR: Incorrect date format or non-existent date.");
                                        }
                                        birth_date = null;
                                       
                                        boolean fecha_valida = false;
                                        while(!fecha_valida){
                                            System.out.println("enter birth date: (dd/MM/yyyy)");
                                            fecha_input = data.nextLine();    
                                            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                            
                                            try{
                                                birth_date = LocalDate.parse(fecha_input , formato);
                                                user.get(i).setBirthDate(birth_date);
                                                fecha_valida = true;
                                            }catch(java.time.format.DateTimeParseException e){
                                                 System.out.println("ERROR incorect data format or non-existen date");
                                            }
                                                
                                        }
                                        validate = false;
                                        while(!validate){
                                            Cities c = new Cities();
                                            c.ListCities();                                            
                                            try{                                       
                                                city_id = data.nextInt();
                                                data.nextLine();
                                                user.get(i).setCityId(city_id);
                                                validate = true;
                                            }catch(InputMismatchException e ){
                                                System.out.println("Incorrect value entered");
                                                data.nextLine();
                                            }
                                        }
                                        
                                        updated_at = LocalDateTime.now();                                        
                                        user.get(i).setUpdatedAt(updated_at);
                                                                         
                                        System.out.println("User successfully updated!.");
                                    }
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
                                
                                
                                System.out.println("Press a key to continue.");
                                res = data.nextLine();
                                
                                break;
                            case 5:
                                
                                System.out.println("::: DELETE USER :::\n");
                                System.out.println("Enter your ID number to delete the user\n");
                                
                                verify_id = verifyId();
                                for(int i = 0 ; i < user.size(); i+=1){
                                    if( user.get(i).getId()== verify_id){
                                        validate_else = true;
                                        user.get(i).setFirstName(" ");
                                        user.get(i).setLastName(" ");
                                        user.get(i).setEmail(" ");
                                        user.get(i).setId(0);
                                        user.get(i).setMobilePhone(" ");
                                        user.get(i).setAddress(" ");
                                        user.get(i).setAge(0);
                                        user.get(i).setBirthDate(birth_date = null);
                                        user.get(i).setCityId(0);
                                        user.get(i).setStatus(" ");
                                        updated_at = LocalDateTime.now();
                                        user.get(i).setUpdatedAt(updated_at);
                                        
                                        System.out.print(" Deleted user! \n");
                                        
                                    }   
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
               
                                System.out.println("Press a key to continue.");
                                res = data.nextLine();
                                     
                                break;
                            case 6:
                                opt_menu_status = false;
                                break;
                            default:
                            System.out.println("wrong option");
                                break;
                                  
                        }
                    }
                    break;
                //cities     
                case 2:
                    
                    opt_menu_status = true;
                    while(opt_menu_status){
                        citiesMainMenu();
                        opt = data.nextInt();
                        data.nextLine();
                        switch(opt){
                            case 1:
                                do{
                                    System.out.println("::: REGISTER CITY :::");
                                
                                    
                                    id_city = unicoId();
                                
                                    System.out.println("name city");
                                    name = data.nextLine();
                                
                                    int numero = ram.nextInt(999)+1;
                                    letras = name.substring(0, 1).toUpperCase() + name.substring(name.length()-2).toUpperCase();
                                    code = letras + "-" + numero;
                                    System.out.println(code);
                                
                                    abbrev = name.substring(0,3).toUpperCase();
                                    System.out.println(abbrev);
                                
                                    System.out.println("Country");
                                    country = data.nextLine();
                                    latitude = 0;
                                    longitude = 0;
                                    try{                               
                                        System.out.println("latitude");
                                        latitude = data.nextFloat();
                                        data.nextLine();
                                 
                                        System.out.println("Longitude");
                                        longitude = data.nextFloat();
                                        data.nextLine();
                                    }catch(InputMismatchException e){
                                        System.out.println("Incorrect value entered");
                                    }                                
                                    
                                        status_city = "on";
                                               
                                
                                    created_at_city = LocalDateTime.now();
                                    
                                
                                    updated_at_city = null;
                                    Cities c = new Cities(id_city, name, code, abbrev, country, latitude, longitude, status_city, created_at_city, updated_at_city);
                                    city.add(c);
                                    
                                    System.out.println("\n city successfully registered!");
                                    System.out.println("\n Do you want to register another user? (y/n)");
                                    res = data.nextLine();
                                
                                }while(res.equals("y"));
                                
                                        
                                break;
                            case 2:
                                System.out.println("::: LIST CITIES :::");
                                for(int i = 0; i < city.size(); i +=1){
                                    System.out.println("city n°: " + (i+1));
                                    city.get(i).ListCity();
                                }
                                System.out.println("Press a key to continue");
                                res = data.nextLine();
                                
                                break;
                            case 3:
                                System.out.println("::: SEARCH CITY :::");
                                System.out.println("Enter the document number to verify if the city exists");
                                verify_id = verifyId();
                                for(int i = 0; i < city.size(); i +=1){
                                   
                                    if( city.get(i).getId() == verify_id){
                                        validate_else = false;
                                        System.out.println("The user exists in the system!");
                                        System.out.println("city N°: " + (i+1));
                                        city.get(i).ListCity();
                                    }
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                        }
                                
                                System.out.println("Press a key to continue.");
                                res = data.nextLine();
                                
                                break;
                            case 4:
                                System.out.println("::: UPDATE CITY :::\n");
                                System.out.println("Enter the document number\n");
                                verify_id = verifyId();
                                for(int i = 0; i < city.size(); i+=1){
                                    if(city.get(i).getId() == verify_id){
                                        validate_else = true;
                                        System.out.println("user data curently\n"
                                                + "user n°" + (i+1));
                                        
                                        city.get(i).ListCity();
                                        
                                        System.out.print("Name city: ");
                                        name = data.nextLine();
                                        city.get(i).setName(name);
                                        
                                        int numeros_alazar = ram.nextInt(999)+1;
                                        letras = name.substring(0,1).toUpperCase() + name.substring(name.length()-2).toUpperCase();
                                        code = letras + "-" + numeros_alazar;
                                        city.get(i).setCode(code);
                                        
                                        abbrev = name.substring(0, 3).toUpperCase();
                                        city.get(i).setAbbrev(abbrev);
                                        
                                        System.out.println("Country: ");
                                        country = data.nextLine();
                                        city.get(i).setCountry(country);
                                        
                                        System.out.println("Latitude: ");
                                        latitude = data.nextFloat();
                                        data.nextLine();
                                        city.get(i).setLatitude(latitude);
                                        
                                        System.out.println("Longitude: ");
                                        longitude = data.nextFloat();
                                        data.nextLine();
                                        city.get(i).setLongitude(longitude);
                                        
                                        status_city = "on";
                                        city.get(i).setStatus(status_city);
                                                
                                        
                                        updated_at_city = LocalDateTime.now();
                                        city.get(i).setUpdateAt(updated_at_city);    
                                        
                                         System.out.println("City successfully updated.\n"); 
                                    }                        
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
                                
                               
                                System.out.print("Press a key to continue.");
                                res = data.nextLine();
                                
                                break;
                            case 5:
                                System.out.println("::: DELET CITY :::");
                                System.out.println("Enter the document number\n");
                                verify_id = verifyId();
                                for(int i = 0; i < city.size(); i +=1){
                                    if(city.get(i).getId() == verify_id){
                                        validate_else = false;
                                        city.get(i).setId(0);
                                        city.get(i).setName(" ");
                                        city.get(i).setCode(" ");
                                        city.get(i).setAbbrev(" ");
                                        city.get(i).setCountry(" ");
                                        city.get(i).setLatitude(0);
                                        city.get(i).setLongitude(0);
                                        city.get(i).setStatus(" ");
                                        updated_at_city = LocalDateTime.now();
                                    }
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
                                
                                System.out.print("Press a key to continue.");
                                res = data.nextLine();
                                break;
                            
                            case 6:
                                opt_menu_status = false;
                                break;
                            
                            default : 
                               System.out.println("option invalid");
                        }
                    }
                    
                    break;
                    
                case 3:
                    opt_menu_status = true;
                    while(opt_menu_status){
                        vehiclesMainMenu();
                        opt = data.nextInt();
                        data.nextLine();
                        switch(opt){
                                case 1:
                                    do{
                                    System.out.println("::: REGISTER VEHICLES :::");
                                    id_vehicle = unicoId();
                                    
                                    System.out.println("Enter the vehicle's VIN");
                                    vin = data.nextLine();
                                    while(!validate){
                                        /*
                                        el método .matches() de la clase String permite verificar 
                                        si una cadena de texto coincide exactamente con un patrón de expresión regular (regex). 
                                        Devuelve un valor booleano (true o false) en este caso si la cadena tiene letras y numeros
                                        */
                                        if(vin.matches("^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9]+$")){
                                            System.out.println("The VIN entered is correct");
                                            validate = true;
                                        }else {
                                          System.out.println("The VIN entered is incorrect; it must contain at least one letter and one number\n."
                                                  + "Please re-enter the VIN!");
                                          vin = data.nextLine();
                                        }
                                    }
                                    System.out.println("Enter the plate number");
                                    plate_number = data.nextLine();
                                    System.out.println(plate_number.length());
                                    validate = false;
                                    while(!validate){
                                        if(plate_number.length() == 6 && plate_number.matches("^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9]+$")){
                                            validate = true;
                                          
                                        }else{
                                          System.out.println("Incorrect license plate number must have 6 characters and be alphanumeri\n"
                                                  + "enter plate number");
                                          plate_number = data.nextLine();
                                        }                                
                                    }
                                   
                                    System.out.println("Enter the vehicle model");
                                    model = data.nextLine();
                                    
                                    System.out.println("Enter the year of the vehicle");
                                    
                                    year = 0;
                                    try{
                                        year = data.nextInt();
                                        data.nextLine();
                                    
                                        validate = false;
                                        while(!validate){
                                            if(String.valueOf(year).length() == 4 && year > 1886 && year < 2026){
                                                validate = true;
                                            }else{
                                                System.out.println("Year admitted disabled\n"
                                                    + "the year begins again");
                                                year = data.nextInt();
                                                data.nextLine();
                                            }
                                        }
                                    }catch(InputMismatchException e){
                                        System.out.println("Incorrect value entered");
                                    }
                                    
                                    System.out.println("Enter color");
                                    color = data.nextLine();
                                    
                                   mileage = 0;
                                            city_id = 0;
                                            brand_id = 0;
                                            validate = false;
                                            while(!validate){
                                                try{
                                                    System.out.println("Enter mileage");
                                                    mileage = data.nextInt();
                                                    data.nextLine();                                                    
                                                    validate = true;
                                                }catch(InputMismatchException e ){
                                                    System.out.println("Incorrect value entered");
                                                    data.nextLine();
                                                }    
                                            }
                                            
                                            validate = false;
                                            while(!validate){
                                                try{
                                                    Cities c_v = new Cities();
                                                    c_v.ListCities();
                                                    city_id = data.nextInt();
                                                    data.nextLine(); 
                                                    validate = true;
                                                }catch(InputMismatchException e ){
                                                    System.out.println("Incorrect value entered");
                                                    data.nextLine();
                                                }
                                            }
                                            
                                            validate = false;
                                            while(!validate){
                                                try{
                                                    brands c_b    = new brands();
                                                    c_b.ListBrands();
                                                    brand_id = data.nextInt();
                                                    data.nextLine();
                                                    validate = true;
                                                }catch(InputMismatchException e){
                                                    System.out.println("Incorrect value entered");
                                                    data.nextLine();
                                                }
                                            }
                                    status_vehicles = "on";
                                    
                                    created_at_vehicle = LocalDateTime.now();
                                    updated_at_vehicle = null;
                                    
                                    vehicles v = new vehicles(id_vehicle, vin, plate_number, model, year, color, mileage, brand_id, city_id, status_vehicles, created_at_vehicle, updated_at_vehicle );
                                    vehicle.add(v);
                                    
                                    System.out.println("\n city successfully registered!");
                                    System.out.println("\n Do you want to register another user? (y/n)");
                                    res = data.nextLine();
                                    
                                    }while(res.equals("y"));
                                    break;
                                case 2:
                                    System.out.println("::: LIST VEHICLES :::\n");
                                    for(int i = 0; i < vehicle.size(); i +=1){
                                        System.out.println("vehicle N°: " + (i+1));
                                        vehicle.get(i).listVehicles();
                                    }
                                    System.out.println("Press a key to continue");
                                    res = data.nextLine();
                                    
                                    break;
                                case 3:
                                    System.out.println("::: SEARCH VEHICLES :::\n");
                                    System.out.println("Enter the id number to verify if the vehicle exists");
                                    verify_id = verifyId();
                                    for(int i = 0; i < vehicle.size(); i +=1){
                                        if(vehicle.get(i).getId() == verify_id){
                                            validate_else = false;
                                            System.out.println("The vehicle exists in the system!");
                                            System.out.println("Vehicle N°: " + (i+1));
                                            vehicle.get(i).listVehicles();
                                        }                                    
                                    }
                                    if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                    }
                                    System.out.println("press to key continue");
                                    res = data.nextLine();
                                    
                                    break;
                                case 4:
                                    System.out.println(":::  UPDATED VEHICLE :::\n");
                                    System.out.println("Enter the id number\n");
                                    verify_id = verifyId();
                                    
                                    for(int i = 0; i < vehicle.size(); i+=1){
                                        if(vehicle.get(i).getId() == verify_id){
                                        validate_else = true;    
                                            
                                            System.out.println("enter vin: ");
                                            vin = data.nextLine();
                                            
                                            validate = false;
                                            while(!validate){
                                                if(vin.matches("^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9]+$")){
                                                    System.out.println("The vin intered is correct");
                                                    vehicle.get(i).setVin(vin);
                                                    validate = true;
                                                    
                                                }else{
                                                     System.out.println("The VIN entered is incorrect; it must contain at least one letter and one number\n."
                                                  + "Please re-enter the VIN!");
                                                     vin = data.nextLine();
                                                         
                                                } 
                                            }
                                            
                                            
                                            System.out.println("enter plate number");
                                            plate_number = data.nextLine();
                                            System.out.println(plate_number.length());
                                            validate = false;
                                            while(!validate){
                                                if(plate_number.length() == 6 && plate_number.matches("^(?=.*[0-9])(?=.*[a-zA-Z])[a-zA-Z0-9]+$")){
                                                    vehicle.get(i).setPlateNumber(plate_number);
                                                    validate = true;
                                          
                                                }else{
                                                    System.out.println("Incorrect license plate number must have 6 characters and be alphanumeri\n"
                                                        + "enter plate number");
                                                    plate_number = data.nextLine();
                                                }                                
                                            }
                                            
                                            
                                           System.out.println("Enter the vehicle model");
                                           model = data.nextLine();
                                           vehicle.get(i).setModel(model);
                                    
                                           System.out.println("Enter the year of the vehicle");
                                    
                                           year = 0;
                                           try{
                                                year = data.nextInt();
                                                data.nextLine();
                                    
                                                validate = false;
                                                while(!validate){
                                                    if(String.valueOf(year).length() == 4 && year > 1886 && year < 2026){
                                                        vehicle.get(i).setYear(year);
                                                        validate = true;
                                                    }else{
                                                        System.out.println("Year admitted disabled\n"
                                                             + "the year begins again");
                                                        year = data.nextInt();
                                                        data.nextLine();
                                                    }
                                                }
                                            }catch(InputMismatchException e){
                                                System.out.println("Incorrect value entered");
                                            }
                                    
                                            System.out.println("Enter color");
                                            color = data.nextLine();
                                            vehicle.get(i).setColor(color);
                                    
                                            mileage = 0;
                                            city_id = 0;
                                            brand_id = 0;
                                            validate = false;
                                            while(!validate){
                                                try{
                                                    System.out.println("Enter mileage");
                                                    mileage = data.nextInt();
                                                    data.nextLine();
                                                    vehicle.get(i).setMileage(mileage);
                                                    validate = true;
                                                }catch(InputMismatchException e ){
                                                    System.out.println("Incorrect value entered");
                                                    data.nextLine();
                                                }    
                                            }
                                            
                                            validate = false;
                                            while(!validate){
                                                try{
                                                    Cities c_v = new Cities();
                                                    c_v.ListCities();
                                                    city_id = data.nextInt();
                                                    data.nextLine();
                                                    vehicle.get(i).setCityId(city_id);
                                                    validate = true;
                                                }catch(InputMismatchException e ){
                                                    System.out.println("Incorrect value entered");
                                                    data.nextLine();
                                                }
                                            }
                                            
                                            validate = false;
                                            while(!validate){
                                                try{
                                                    brands c_b    = new brands();
                                                    c_b.ListBrands();
                                                    brand_id = data.nextInt();
                                                    data.nextLine();
                                                    vehicle.get(i).setBrandId(brand_id);
                                                    validate = true;
                                                }catch(InputMismatchException e){
                                                    System.out.println("Incorrect value entered");
                                                    data.nextLine();
                                                }
                                            }
                                            status_vehicles = "on";
                                    
                                            
                                            updated_at_vehicle = LocalDateTime.now();
                                            vehicle.get(i).setUpdatedAt(updated_at_vehicle);
                                            
                                    
                                            System.out.println("\n Vehicle successfully updated!");
                                        }
                                    }
                                    if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                    }
                                    System.out.println("\n Press any key to continue.");
                                    res = data.nextLine();
                                    break;
                                case 5:
                                    System.out.println("::: DELET VEHICLE :::\n");
                                    System.out.println("Enter the id number\n");
                                    verify_id = verifyId();
                                    
                                    for(int i = 0; i< vehicle.size(); i +=1){
                                        if(vehicle.get(i).getId() == verify_id){
                                            validate_else = true;
                                            System.out.println("vehicle removed!");
                                            
                                            vehicle.get(i).setVin(" ");
                                            vehicle.get(i).setPlateNumber(" ");
                                            vehicle.get(i).setModel(" ");
                                            vehicle.get(i).setYear(0);
                                            vehicle.get(i).setColor(" ");
                                            vehicle.get(i).setMileage(0);
                                            vehicle.get(i).setBrandId(0);
                                            vehicle.get(i).setCityId(0);
                                            vehicle.get(i).setStatus(" ");
                                            vehicle.get(i).setCreatedAt(null);
                                            vehicle.get(i).setUpdatedAt(null);                         
                                        }
                                    }
                                    if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                    }
                                    
                                    System.out.println("press to key continue");
                                    res = data.nextLine();
                                    break;
                                    
                                case 6:
                                    opt_menu_status = false; 
                                    break;
                                default:
                                    System.out.println("option invalid!");
                                    break;
                        }                     
                    }
                    break;
                case 4:
                    opt_menu_status = true;
                    while(opt_menu_status){
                        brandsMainMenu();
                        opt = data.nextInt();
                        data.nextLine();
                        switch(opt){
                            case 1:
                                System.out.println("::: CREATED REGISTER  BRAND :::\n");
                                do{
                                    System.out.println("id: ");
                                    id_brand = unicoId();
                                
                                    System.out.println("name brand: ");
                                    name_brand = data.nextLine();
                                
                                    System.out.println("code: ");
                                    String letras_brand = name_brand.substring(0, 3);
                                    Random Random_b = new Random();
                                    int numeros_b = Random_b.nextInt(998)+1;
                                    code_brand = letras_brand + "-" + numeros_b;
                                
                                    abbrev_brand = name_brand.substring(0, 3).toUpperCase();
                                
                                    Cities c_b = new Cities();
                                    c_b.ListCities();
                                    city_id = data.nextInt();
                                    data.nextLine();
                                
                                    System.out.println("description: ");
                                    description = data.nextLine();
                                
                                    status_brand = "On";
                                
                                    created_at_brand = LocalDateTime.now();
                                
                                    updated_at_brand = null;
                                
                                    brands b = new brands(id_brand, name_brand, code_brand, abbrev_brand, city_id, description, status_brand, created_at_brand, updated_at_brand );
                                    brand.add(b);
                                    
                                    System.out.println("\n city successfully registered!");
                                    System.out.println("\n Do you want to register another user? (y/n)");
                                    res = data.nextLine();
                                    
                                }while(res.equals("y"));
                                break;
                                 
                            case 2:
                                System.out.println("::: LIST BRANDS :::\n");
                                for(int i = 0; i < brand.size(); i += 1){
                                    System.out.println("Brand N°:" + (i+1));
                                    brand.get(i).list();
                                }
                                System.out.println("Press a key to continue");
                                res = data.nextLine();
                                
                                break;
                            
                            case 3:
                                System.out.println("::: SEARCH BRANDS :::\n");
                                System.out.println("Enter the id number to verify if the vehicle exists");
                                verify_id = verifyId();
                                
                                for(int i = 0; i < brand.size(); i+=1){
                                    if(brand.get(i).getId() == verify_id){
                                        validate_else = true;
                                        System.out.println("The Brand exists in the system!");
                                        System.out.println("user N°: " + (i+1));
                                        brand.get(i).list();
                                        
                                    }
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
                                System.out.println("Press a key to continue");
                                res = data.nextLine();
                                break;
                                
                            case 4:
                                System.out.println("::: UPDATED BRAND :::\n");
                                System.out.println("Enter the id number\n");
                                verify_id = verifyId();
                                
                                for(int i = 0; i < brand.size(); i +=1){
                                    if(brand.get(i).getId() == verify_id){                           
                                    validate_else = true;
                                    System.out.println("name brand: ");
                                    name_brand = data.nextLine();
                                    brand.get(i).setName(name_brand);
                                    
                                    System.out.println("code: ");
                                    String letras_brand = name_brand.substring(0, 3);
                                    Random Random_b = new Random();
                                    int numeros_b = Random_b.nextInt(998)+1;
                                    code_brand = letras_brand + "-" + numeros_b;
                                    brand.get(i).setCode(code_brand);
                                    
                                    abbrev_brand = name_brand.substring(0, 3).toUpperCase();
                                    brand.get(i).setAbbrev(abbrev_brand);
                                    
                                    Cities c_b = new Cities();
                                    c_b.ListCities();
                                    city_id = data.nextInt();
                                    data.nextLine();
                                    brand.get(i).setCityId(city_id);
                                    
                                    System.out.println("description: ");
                                    description = data.nextLine();
                                    brand.get(i).setDescription(description);
                                    
                                    status_brand = "On";
                                    brand.get(i).setStatus(status_brand);
                                    
                                    updated_at_brand = LocalDateTime.now();
                                    brand.get(i).setUpdatedAt(updated_at_brand);
                                    
                                    }                                
                                } 
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
                                
                                System.out.println("Press a key to continue");
                                res = data.nextLine();
                                break;
                                
                            case 5:
                                
                                System.out.println("::: DELET BRAND :::\n");
                                System.out.println("Enter the id number\n");
                                    
                                verify_id = verifyId();
                                for(int i = 0; i < brand.size(); i +=1){
                                    if(brand.get(i).getId() == verify_id){
                                        validate_else = true;
                                        System.out.println("Brand removed!");
                                        brand.get(i).setName(" ");
                                        brand.get(i).setCode(" ");
                                        brand.get(i).setAbbrev(" ");
                                        brand.get(i).setCityId(0);
                                        brand.get(i).setDescription(" ");
                                        brand.get(i).setStatus(" ");
                                        brand.get(i).setCreatedAt(null);
                                        brand.get(i).setUpdatedAt(null);
                                        
                                    }
                                }
                                if(!validate_else == false){
                                        System.out.println("user does not exist in the system");
                                }
                                System.out.println("Press a key to continue");
                                res = data.nextLine();
                                break;
                                
                            case 6:
                                opt_menu_status = false;
                                break;
                                
                            default:
                                System.out.println("option invalid!");
                                break;
                        }
                    }
                    break;
                default:
                    System.out.println("option invalid!");
                    break;
            }
        }
    }
}
