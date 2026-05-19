/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import examen.parcial.ejercicio1;
import examen.parcial.ejercicio2;
import examen.parcial.ejercicio3;


public class ExamenParcial {
    public static void main(String[] args) {
        int[]arr1= {1,2,3,5,8};
        System.out.println("problema1 " + ejercicio1.Ordenamiento(arr1, 0));
         
        int[] arr2 = {8,3,10,5,7};
        int[]res2 = ejercicio2.segundoMayor(arr2, 0, arr2.length - 1);
        System.out.println("problema2 " + res2[1]);
        
        int[]arr3 = {3,1,2};
        System.out.println("problema3 " + ejercicio3.Inversiones(arr3, 0, arr3.length -1));
    }
}
