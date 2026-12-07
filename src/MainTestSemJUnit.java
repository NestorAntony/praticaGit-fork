import java.util.Arrays;

public class MainTestSemJUnit {

    public static void main(String[] args) {
        testarBubbleSort();
        testarMergeSort();
        System.out.println("Todos os casos de teste passaram com sucesso!");
    }

    private static void testarBubbleSort() {
        // Caso 1: Array desordenado comum
        int[] entrada1 = {64, 34, 25, 12, 22, 11, 90};
        int[] esperado1 = {11, 12, 22, 25, 34, 64, 90};
        Main.bubbleSort(entrada1);
        assert Arrays.equals(entrada1, esperado1) : "Falha no Bubble Sort (Caso 1)";

        // Caso 2: Array com negativos, zero e duplicados
        int[] entrada2 = {5, -3, 8, -3, 0, 2};
        int[] esperado2 = {-3, -3, 0, 2, 5, 8};
        Main.bubbleSort(entrada2);
        assert Arrays.equals(entrada2, esperado2) : "Falha no Bubble Sort (Caso 2)";
    }

    private static void testarMergeSort() {
        // Caso 1: Array desordenado comum
        int[] entrada1 = {38, 27, 43, 3, 9, 82, 10};
        int[] esperado1 = {3, 9, 10, 27, 38, 43, 82};
        Main.mergeSort(entrada1, 0, entrada1.length - 1);
        assert Arrays.equals(entrada1, esperado1) : "Falha no Merge Sort (Caso 1)";

        // Caso 2: Array com negativos, zero e duplicados
        int[] entrada2 = {10, -1, 4, -1, 0, -5};
        int[] esperado2 = {-5, -1, -1, 0, 4, 10};
        Main.mergeSort(entrada2, 0, entrada2.length - 1);
        assert Arrays.equals(entrada2, esperado2) : "Falha no Merge Sort (Caso 2)";
    }
}
