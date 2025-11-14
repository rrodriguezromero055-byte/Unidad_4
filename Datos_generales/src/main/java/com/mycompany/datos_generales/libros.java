/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.datos_generales;

/**
 *
 * @author Romero
 */
public class libros extends Datos_generales{
   
    public void registrar(){
        System.out.println("Coloque el nombre del libro: ");
        titulo=leer.nextLine();
        System.out.println("Coloque el codigo del libro: ");
        codigo=leer.nextLine();
        System.out.println("Coloque el precio del libro: ");
        precio=leer.nextInt();
    }
    public void consultar(){
        System.out.println("el nommbre del libro es: "+titulo);
        System.out.println("EL codigo del libro es: "+codigo);
        System.out.println("El precio del libro es: "+precio);
    }
    
        
    
}
