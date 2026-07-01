package src;
public class ejercicio_3 {
    public static void main(String[] args) {
        int[] arreglo = {10, 20, 30, 40, 50};
        // Forma tradicional:
        // int i = 0;
        // int j = arreglo.length - 1;
        // while (i < j) {
        //     System.out.println(arreglo[i] + " - " + arreglo[j]);
        //     i++;
        //     j--;
        // }
        // Forma abreviada:
        for (int i = 0, j = arreglo.length - 1; i < j; i++, j--) {
            System.out.println(arreglo[i] + " - " + arreglo[j]);
        }

    }
}
