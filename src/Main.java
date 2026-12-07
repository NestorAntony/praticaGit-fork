import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[] dadosOriginais = {64, 34, 25, 12, 22, 11, 90};

        // Testando o Bubble Sort
        int[] vetorBubble = Arrays.copyOf(dadosOriginais, dadosOriginais.length)//;
        bubbleSort(vetorBubble);
        System.out.println("Ordenado com Bubble Sort: " + Arrays.toString(vetorBubble));

        // Testando o Merge Sort
        int[] vetorMerge = Arrays.copyOf(dadosOriginais, dadosOriginais.length);
        mergeSort(vetorMerge, 0, vetorMerge.length - 1);
        System.out.println("Ordenado com Merge Sort:  " + Arrays.toString(vetorMerge));
    }

    // 1. Método Bubble Sort (Complexidade: O(n²))
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean trocou;

        for (int i = 0; i < n - 1; i++) {
            trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Troca os elementos adjacentes
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    trocou = true;
                }
            }
            // Se não houve troca nesta passagem, o array já está ordenado
            if (!trocou) {
                break;
            }
        }
    }

    // 2. Método Merge Sort (Complexidade: O(n log n))
    public static void mergeSort(int[] arr, int inicio, int fim) {
        if (inicio < fim) {
            int meio = inicio + (fim - inicio) / 2;

            // Divide o array em duas metades
            mergeSort(arr, inicio, meio);
            mergeSort(arr, meio + 1, fim);

            // Intercala (mescla) as duas metades ordenadas
            intercalar(arr, inicio, meio, fim);
        }
    }

    // Método auxiliar do Merge Sort para unir os subarrays
    private static void intercalar(int[] arr, int inicio, int meio, int fim) {
        int n1 = meio - inicio + 1;
        int n2 = fim - meio;

        int[] esquerda = new int[n1];
        int[] direita = new int[n2];

        for (int i = 0; i < n1; i++) {
            esquerda[i] = arr[inicio + i];
        }
        for (int j = 0; j < n2; j++) {
            direita[j] = arr[meio + 1 + j];
        }

        int i = 0, j = 0, k = inicio;

        while (i < n1 && j < n2) {
            if (esquerda[i] <= direita[j]) {
                arr[k] = esquerda[i];
                i++;
            } else {
                arr[k] = direita[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = esquerda[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = direita[j];
            j++;
            k++;
        }
    }
}
