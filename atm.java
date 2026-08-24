/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstlab_01;
import java.util.Scanner;
/**
 *
 * @author Raees
 */
public class atm{

    public static void main(String[] args) {

        /*int num1=0;
    int num2=0;
    Scanner read = new Scanner(System.in);
    System.out.println("Please Enter value for num1:");
    num1=read.nextInt();
        System.out.println("Please Enter value for num1:");
    num2=read.nextInt();
    
      System.out.println( "Before wapping num1:"+num1+", Num2 : "+num2);
     num1=num1+num2;
     num2=num1-num2;
     num1=num1-num2;
   System.out.println( "After wapping num1:"+num1+", Num2 : "+num2);
     */
        
    /* 
        
        // Task 7: Create 2 d arrays on integer data types, print the diagonal values
using loops on the console.
     Scanner read = new Scanner(System.in);
        System.out.println("Please Enter any symbol for ASCCII code");
     char letter = read.next().charAt(0);
     System.out.println("The ASCII code for"+letter+" is :"+ (int)letter);
     */
    int correct_pincode=5540;
    int user_pincode=0;
        
        Scanner read =new Scanner(System.in);
        
        int attempts=1;
        do{
        System.out.println("Please Enter pincode");    
        user_pincode=read.nextInt();
        if(user_pincode==correct_pincode)
        {
            System.out.println("Welcome");
            break;
        }
        if(attempts++ ==3)
        {
            System.out.println("Sorry, You have entered 3 times wrong pin code, \nyour atm card is captured by the bank");
            break;
        
        }
            System.out.print("Re-");
        
        }while(attempts<=3);  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
     
     
     
     
     
     
        
        
        
    }
}
