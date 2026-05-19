/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen.parcial;

public class ejercicio3 {

    public static int Inversiones(int[] arreglo, int inicio, int fin) {
        if (inicio >= fin) {
            return 0;
        }

        int medio = (inicio + fin) / 2;

        int izquierda = Inversiones(arreglo, inicio, medio);
        int derecha = Inversiones(arreglo, medio + 1, fin);

        int mezcla = mezclarYContar(arreglo, inicio, medio, fin);

        return izquierda + derecha + mezcla;
    }

    public static int mezclarYContar(int[] arreglo, int inicio, int medio, int fin) {
        int[] temporal = new int[fin - inicio + 1];
        int i = inicio;      
        int j = medio + 1;  
        int k = 0;          
        int contador = 0;    

        while (i <= medio && j <= fin) {
            if (arreglo[i] <= arreglo[j]) {
                temporal[k] = arreglo[i];
                i++;
            } else {
                temporal[k] = arreglo[j];
                j++;

                contador = contador + (medio - i + 1);
            }
            k++;
        }

        while (i <= medio) {
            temporal[k] = arreglo[i];
            i++;
            k++;
        }

        while (j <= fin) {
            temporal[k] = arreglo[j];
            j++;
            k++;
        }

        // Copiar el arreglo ordenado temporal de vuelta al arreglo original
        for (int x = 0; x < temporal.length; x++) {
            arreglo[inicio + x] = temporal[x];
        }

        return contador;
    }

    public static void main(String[] args) {
        int[] arreglo = {3, 1, 2};
        int resultado = Inversiones(arreglo, 0, arreglo.length - 1);

        System.out.println("Cantidad de inversiones: " + resultado);
    }
}