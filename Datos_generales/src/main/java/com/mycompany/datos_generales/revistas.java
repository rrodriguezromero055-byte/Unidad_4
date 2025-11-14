/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.datos_generales;

/**
 *
 * @author Romero
 */
public class revistas extends Datos_generales {
  public void registrar(){
        System.out.println("Coloque el nombre de la revista: ");
        titulo=leer.nextLine();
        System.out.println("Coloque el codigo de la revista: ");
        codigo=leer.nextLine();
        System.out.println("Coloque el precio de la revista: ");
        precio=leer.nextInt();
    }
    public void consultar(){
        System.out.println("El nommbre de la revista es: "+titulo);
        System.out.println("EL codigo de la revista es: "+codigo);
        System.out.println("El precio de la revista es: "+precio);
    }  
}
