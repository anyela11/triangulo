/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.anyela;

import java.util.Scanner;
/**
 *
 * @author wilchamer
 */
public class Triangul {
    
    Scanner sc = new Scanner(System.in);
    
    private double base;
    private double altura;
    private double area;
    
    public void setbase(){
        System.out.println("ingrese la base:");
        base = sc.nextDouble();
    }
   public void setAltura(){
       System.out.println("ingrese la altura:");
       altura = sc.nextDouble();
   
   
       
   }
   public void CalcularArea(){
       area = (base*altura)/ 2;
       
   }
   public double getArea(){
       return area;
   }
       
   
   public static void main(String[]args){
       
       Triangulo triangulo = new Triangulo();
       
       triangulo.setBase();
       triangulo.setAltura();
       triangulo.CalcularArea();
       
       System.out.println("area del triangulo:"+ triangulo.getArea());
   }
}
   
            
        
    
