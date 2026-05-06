public class Shell {
 
   public int[] sort(int[] original, boolean asc) {
        // Se clona el arreglo
        int[] arr = original.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 1;

        System.out.println("\n——— METODO SHELL ———\n");

        System.out.println("Arreglo original:");
        for (int n : arr) System.out.printf("%4d", n);
        System.out.println("\n");

        int gap = 4;

        while (gap > 0) {

            for (int i = gap; i < arr.length; i++) {

                int j = i;

                System.out.printf("I%-3d", iteraciones);

                for (int n : arr) System.out.printf("%4d", n);

                while (j >= gap) {

                    comparaciones++;

                    int a = j - gap;
                    int b = j;

                    System.out.printf("   gap=%d   a=%d   b=%d   [a]=%d   [b]=%d",
                            gap, a, b, arr[a], arr[b]);

                    if ((asc && arr[b] < arr[a]) || (!asc && arr[b] > arr[a])) {

                        int temp = arr[b];
                        arr[b] = arr[a];
                        arr[a] = temp;

                        cambios++;

                        System.out.println("   cambio=si");

                        // mostrar solo los que cambian
                        System.out.print("       ");
                        for (int k = 0; k < arr.length; k++) {
                            if (k == a || k == b)
                                System.out.printf("%4d", arr[k]);
                            else
                                System.out.print("    ");
                        }
                        System.out.println();

                        j -= gap;

                        if (j >= gap) System.out.print("       ");

                    } else {
                        System.out.println("   cambio=no");
                        break;
                    }
                }

                iteraciones++;
                System.out.println();
            }

            gap = gap / 2;
        }

        System.out.print("end  ");
        for (int n : arr) System.out.printf("%4d", n);

        System.out.println("\nCOMPARACIONES = " + comparaciones);
        System.out.println("CAMBIOS = " + cambios);
        System.out.println("ITERACIONES = " + (iteraciones - 1));

        return arr;
        }
}
