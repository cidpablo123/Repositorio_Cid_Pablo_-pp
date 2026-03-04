/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial_pablo_cid;

import java.util.Scanner;

/**
 *
 * @author 2511TK0506523
 */
public class Sueldos {
  public static void main(String [] args){ 
      double HT, TPH, DESCUENTO, SB, SN;
      String Nombre;
      Scanner lectura=new Scanner(System.in);

        System.out.println("Ingresa el nombre del vendedor");
     Nombre = lectura.nextLine();    
      System.out.println("Ingresar las horas trabajadas:");
     HT=lectura.nextDouble();
      System.out.println("Ingresar la tarifa por hora:");
     TPH=lectura.nextDouble();
     
      SB= HT*TPH;
      DESCUENTO= SB*0.13;
      SN= SB - DESCUENTO;
      
      System.out.println("El sueldo bruto es: "+SB);
      System.out.println("El descuento es: "+DESCUENTO);
      System.out.println("El sueldo bruto es: "+SN);
}
}