/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask5;
import javax.swing.*;
/**
 *
 * @author lab_services_student
 */
public class IceTask5 {

    public static void main(String[] args) {
        
    
         String input= JOptionPane.showInputDialog("Enter number");
        int number= Integer.parseInt(input);
       
        if (number > 10)
        {
             
         JOptionPane.showMessageDialog(null," Number is greater than 10");}

        int mark =78;
        if(mark>=50)
        {
            System.out.println("you passed the exam");
        }
        else
        {
            System.out.println("you failed the exam");
        }
        
        int AGE= 18;
        if(AGE>=18)
        {
            System.out.println("you are eligible to vote");
            System.out.println("please proceed to registration");
            System.out.println("bring your ID document");
        }
        else
        {
            System.out.println("you are not eligible to vote");
            System.out.println("you can't proceed with registration");
        }
       
        int age= 39;
        boolean hasLicense= true;
       
        if(age >=18)
        {
        if(hasLicense)
        {
            System.out.println("you can drive");
        }
        else 
        {
         System.out.println("you are too young to drive");
        }
        }
        else
        {
                System.out.println("you need a drivers license");
        }
        }
         
    }
    
    
