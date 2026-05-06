public class Insertion {

    public int[] sort(int[] original, boolean asc) {
        
        // Se clona el arreglo
        int[] arr = original.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n==== METODO INSERCION ====\n");

        System.out.println("Arreglo original:");
        for (int n : arr) System.out.printf("%4d", n);
        System.out.println();

        // Recorre desde la segunda posición
        for (int i = 1; i < arr.length; i++) {

            iteraciones++;

            System.out.printf("\nI%-3d", i);
            for (int n : arr) System.out.printf("%4d", n);

            for (int j = i; j > 0; j--) {

                comparaciones++;

                int a = j - 1;
                int b = j;

                System.out.printf("   gap=1   a=%d   b=%d   [a]=%d   [b]=%d",
                                  a, b, arr[a], arr[b]);

                if ((asc && arr[b] < arr[a]) || (!asc && arr[b] > arr[a])) {

                    int temp = arr[b];
                    arr[b] = arr[a];
                    arr[a] = temp;

                    cambios++;

                    System.out.println("   cambio=si");

                    // mostrar arreglo actualizado
                    System.out.print("       ");
                    for (int n : arr) System.out.printf("%4d", n);
                    System.out.println();

                } else {
                    System.out.println("   cambio=no");
                    break;
                }
            }
        }

        System.out.print("\nend  ");
        for (int n : arr) System.out.printf("%4d", n);

        System.out.println("\nCOMPARACIONES = " + comparaciones);
        System.out.println("ITERACIONES = " + iteraciones);
        System.out.println("CAMBIOS = " + cambios);

        return arr;
    }
}
