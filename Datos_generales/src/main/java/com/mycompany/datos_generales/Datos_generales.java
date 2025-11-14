/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datos_generales;

/**
 *
 * @author Romero
 */
import java.util.Scanner;
public abstract class Datos_generales  {
Scanner leer=new Scanner(System.in);
    protected String titulo;
    protected String codigo;
    protected int precio;
    
    
    public abstract void registrar();
    
    public abstract void consultar();
    
    libros libros1=new libros();
    revistas revistas1=new revistas();
    
    
    
}
