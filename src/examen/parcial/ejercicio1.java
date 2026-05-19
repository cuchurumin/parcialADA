/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen.parcial;

import java.util.Arrays;

public class ejercicio1 {

    public static boolean Ordenamiento(int[] arreglo, int posicion) {

        if (posicion == arreglo.length - 1) {
            return true;
        }

        if (arreglo[posicion] > arreglo[posicion + 1]) {
            return false;
        }

        return Ordenamiento(arreglo, posicion + 1);
    }

    public static void main(String[] args) {
        int[] arreglo1 = {1, 2, 3, 5, 8};
        int[] arreglo2 = {1, 4, 2, 8};

        System.out.println("Ejemplo 1: " + Arrays.toString(arreglo1));
        System.out.println("Resultado esperado: " + Ordenamiento(arreglo1, 0));
        
        System.out.println("Ejemplo 2: " + Arrays.toString(arreglo2));
        System.out.println("Resultado esperado: " + Ordenamiento(arreglo2, 0));
    }
}

