/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rolldices;

import java.util.Scanner;
import java.util.Random;


public class RollDices {
    
    public static int rollDices(){
    Random random = new Random();
    return random.nextInt(6)+1;
    }

    public static void main(String[] args) {
        Scanner data=new Scanner(System.in);
        
        int lives=5, dices1, dices2 , consecutive_pairs=0 ,  total_launches=0 , odd_sum=0 , add_evens=0 , equal_dice=0;
        String player_name, key;
        boolean status = true;
        System.out.println("::: WELCOME TO ROLL DICES :::");
        System.out.println("Your player name: ");
        player_name=data.nextLine();
        while(status){
        
        
        System.out.println("\n Press any key to start the game");
        key = data.nextLine();
        dices1 = rollDices();
        dices2 = rollDices();
        total_launches +=1;
        System.out.println("Numero de lanzamientos totales: " +  total_launches);
        
        
        System.out.println("Player name: " + player_name);
        System.out.println("player lives: " + lives);
        System.out.println("dice 1: " + dices1);
        System.out.println("dice 2: " + dices2);
        
            if((dices1 + dices2)%2 == 1){
                lives -=1;
                
                odd_sum += 1;
                consecutive_pairs = 0;
                System.out.println("total consecutive pairs: " + consecutive_pairs);
                if(lives == 0){
                    System.out.println("GAME OVER!");
                    status = false;   
                } 
            }else if((dices1 + dices2)%2 == 0){
                add_evens +=1;
                
                if(dices1 == dices2){
                    equal_dice +=1;         
                    consecutive_pairs += 1;
                    System.out.println("total consecutive pairs: " + consecutive_pairs);
                
                    if(consecutive_pairs == 3){
                        System.out.println(" you win");
                        status = false;
                    }else{
                        if(dices1 == 6 && dices2 == 6){
                        lives += 1;
                        }
                    }
                
                }            
            
            
            }
        }
        System.out.println("the total number of throws is: " + total_launches);
             System.out.println("Total number of shots with even sum generated is:" +  add_evens);
             System.out.println("Total odd-sum shots generated is: " + odd_sum);
             System.out.println("Total number of rolls with matching dice generated is: " + equal_dice);
        
    }
}
