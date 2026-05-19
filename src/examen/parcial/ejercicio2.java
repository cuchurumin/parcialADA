/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen.parcial;

public class ejercicio2 {

    public static int[] segundoMayor(int[] arreglo, int inicio, int fin) {

        if (inicio == fin) {
            return new int[] {arreglo[inicio], Integer.MIN_VALUE};
        }

        if (fin == inicio + 1) {
            if (arreglo[inicio] > arreglo[fin]) {
                return new int[] {arreglo[inicio], arreglo[fin]};
            } else {
                return new int[] {arreglo[fin], arreglo[inicio]};
            }
        }

        int medio = (inicio + fin) / 2;

        int[] izquierda = segundoMayor(arreglo, inicio, medio);
        int[] derecha = segundoMayor(arreglo, medio + 1, fin);

        int mayor;
        int segundo;

        if (izquierda[0] > derecha[0]) {
            mayor = izquierda[0];
            segundo = Math.max(izquierda[1], derecha[0]);
        } else {
            mayor = derecha[0];
            segundo = Math.max(derecha[1], izquierda[0]);
        }

        return new int[] {mayor, segundo};
    }

    public static void main(String[] args) {

        int[] arreglo = {8, 3, 10, 5, 7};

        int[] resultado = segundoMayor(arreglo, 0, arreglo.length - 1);

        System.out.println("Mayor: " + resultado[0]);
        System.out.println("Segundo mayor: " + resultado[1]);
    }
}
