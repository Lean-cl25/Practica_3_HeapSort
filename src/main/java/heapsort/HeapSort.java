package heapsort;

import java.util.Comparator;

public class HeapSort {

    public static <E> void sort(
            E[] elements, Comparator<? super E> cmp) {
        new BinaryHeap<>(elements, cmp).heapSort();
    }

    public static <E extends Comparable<? super E>> void sort(
            E[] elements) {
        sort(elements, Comparator.naturalOrder());
    }

    static class BinaryHeap<E> {

        final E[] elements;
        final Comparator<? super E> comparator;
        int heapSize;

        BinaryHeap(E[] elements, Comparator<? super E> comparator) {
            this.elements = elements;
            this.comparator = comparator;
            this.heapSize = 0;
        }

        static int parent(int i) { return (i - 1) / 2; }
        static int left(int i)   { return 2 * i + 1; }
        static int right(int i)  { return 2 * i + 2; }

        boolean hasParent(int i) { return i > 0; }
        boolean hasLeft(int i)   { return left(i) < heapSize; }
        boolean hasRight(int i)  { return right(i) < heapSize; }

        /** Compara los elementos de las posiciones i y j. */
        int compare(int i, int j) {
            return comparator.compare(elements[i], elements[j]);
        }

        void swap(int i, int j) {
            E tmp = elements[i];
            elements[i] = elements[j];
            elements[j] = tmp;
        }

        /** Índice del hijo mayor de i. Precondición: hasLeft(i). */
        int largestChild(int i) {
            int l = left(i);
            if (hasRight(i) && compare(right(i), l) > 0) {
                return right(i);
            }
            return l;
        }

        /** Hunde el elemento de la posición i hasta restablecer la propiedad de max-heap. */
        void siftDown(int i) {
            while (hasLeft(i)) {
                int child = largestChild(i);
                if (compare(i, child) >= 0) {
                    return; // ya es >= que sus hijos: terminado
                }
                swap(i, child);
                i = child;
            }
        }

        /** Convierte todo el array en un max-heap en O(n). */
        void heapify() {
            heapSize = elements.length;
            for (int i = heapSize / 2 - 1; i >= 0; i--) {
                siftDown(i);
            }
        }

        /**
         * Coloca la raíz como primer elemento del sufijo y arregla el heap.
         * La raíz no desaparece: se queda en la posición heapSize (tras decrementarlo).
         */
        void moveRootToSuffix() {
            swap(0, heapSize - 1);
            heapSize--;
            siftDown(0);
        }

        void heapSort() {
            heapify();                 // fase 1
            while (heapSize > 0) {     // fase 2
                moveRootToSuffix();
            }
        }
    }

}
