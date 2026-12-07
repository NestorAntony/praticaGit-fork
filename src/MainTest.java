import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class MainTest {

    // --- TESTES PARA O BUBBLE SORT ---

    @Test
    void testBubbleSortArrayDesordenado() {
        int[] entrada = {64, 34, 25, 12, 22, 11, 90};
        int[] esperado = {11, 12, 22, 25, 34, 64, 90};

        Main.bubbleSort(entrada);

        assertArrayEquals(esperado, entrada, "O Bubble Sort deve ordenar corretamente um array padrão.");
    }

    @Test
    void testBubbleSortComNegativosEDuplicados() {
        int[] entrada = {5, -3, 8, -3, 0, 2};
        int[] esperado = {-3, -3, 0, 2, 5, 8};

        Main.bubbleSort(entrada);

        assertArrayEquals(esperado, entrada, "O Bubble Sort deve lidar com números negativos e repetidos.");
    }

    // --- TESTES PARA O MERGE SORT ---

    @Test
    void testMergeSortArrayDesordenado() {
        int[] entrada = {38, 27, 43, 3, 9, 82, 10};
        int[] esperado = {3, 9, 10, 27, 38, 43, 82};

        Main.mergeSort(entrada, 0, entrada.length - 1);

        assertArrayEquals(esperado, entrada, "O Merge Sort deve ordenar corretamente um array padrão.");
    }

    @Test
    void testMergeSortComNegativosEDuplicados() {
        int[] entrada = {10, -1, 4, -1, 0, -5};
        int[] esperado = {-5, -1, -1, 0, 4, 10};

        Main.mergeSort(entrada, 0, entrada.length - 1);

        assertArrayEquals(esperado, entrada, "O Merge Sort deve lidar com números negativos e repetidos.");
    }
}
