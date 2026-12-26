/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

/**
 *
 * @author brian
 */
public class Empleado extends Persona{ /* Final: No podemos heredar de la clase padre*/
    
    /* No compila: imprimir() es final en Persona, por lo que no se puede sobreescribir.
       Descomenta el metodo para ver el error del compilador. */
//    @Override /*decimos que el metodo esta en la clase padre*/
//    public void imprimir(){
//        System.out.println("Metodo imprimir desde clase hija");
//    }
}